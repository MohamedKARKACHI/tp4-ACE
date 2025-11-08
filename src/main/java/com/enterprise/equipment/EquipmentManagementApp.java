package com.enterprise.equipment;

import entities.Equipment;
import entities.Room;
import services.EquipmentService;
import services.RoomService;
import util.HibernateUtil;

import java.util.Date;

/**
 * Main application class for Equipment Management System
 * Demonstrates CRUD operations and entity relationships
 */
public class EquipmentManagementApp {
    
    public static void main(String[] args) {
        System.out.println("=== Equipment Management System ===");
        System.out.println("Initializing application...\n");
        
        RoomService roomService = new RoomService();
        EquipmentService equipmentService = new EquipmentService();

        try {
            // Create and insert rooms
            Room room1 = new Room("LAB-A101");
            Room room2 = new Room("LAB-B202");
            Room room3 = new Room("OFFICE-C303");
            
            System.out.println("Creating rooms...");
            roomService.create(room1);
            roomService.create(room2);
            roomService.create(room3);
            System.out.println("Rooms created successfully.\n");

            // Create and insert equipment
            System.out.println("Creating equipment...");
            Equipment equipment1 = new Equipment("EQ-001", new Date(), room1);
            Equipment equipment2 = new Equipment("EQ-002", new Date(), room2);
            Equipment equipment3 = new Equipment("EQ-003", new Date(System.currentTimeMillis() - 86400000L), room1);
            Equipment equipment4 = new Equipment("EQ-004", new Date(), room3);
            
            equipmentService.create(equipment1);
            equipmentService.create(equipment2);
            equipmentService.create(equipment3);
            equipmentService.create(equipment4);
            System.out.println("Equipment created successfully.\n");

            // Display all rooms and their equipment
            System.out.println("=== Rooms and Equipment ===");
            for (Room room : roomService.findAll()) {
                System.out.println("Room: " + room.getRoomCode() + " (ID: " + room.getRoomId() + ")");
                if (room.getEquipmentList() != null && !room.getEquipmentList().isEmpty()) {
                    for (Equipment equipment : room.getEquipmentList()) {
                        System.out.println("  └─ Equipment: " + equipment.getReference() + 
                                         " (Purchase Date: " + equipment.getPurchaseDate() + ")");
                    }
                } else {
                    System.out.println("  └─ No equipment assigned");
                }
                System.out.println();
            }

            // Use the findEquipmentByPurchaseDateRange method
            Date startDate = new Date(System.currentTimeMillis() - 172800000L); // 2 days ago
            Date endDate = new Date(); // Today
            System.out.println("=== Equipment purchased between " + startDate + " and " + endDate + " ===");
            for (Equipment equipment : equipmentService.findEquipmentByPurchaseDateRange(startDate, endDate)) {
                System.out.println(equipment.getReference() + " purchased on " + equipment.getPurchaseDate());
            }
            
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Shutdown Hibernate
            HibernateUtil.shutdown();
            System.out.println("\nApplication terminated.");
        }
    }
}

