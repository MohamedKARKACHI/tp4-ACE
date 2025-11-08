import entities.Equipment;
import entities.Room;
import services.EquipmentService;
import services.RoomService;

import java.util.Date;

/**
 * Integration test class for Equipment Management System
 * Tests the complete workflow of room and equipment management
 */
public class EquipmentManagementTest {

    public static void main(String[] args) {
        RoomService roomService = new RoomService();
        EquipmentService equipmentService = new EquipmentService();

        System.out.println("=== Equipment Management Integration Test ===\n");

        try {
            // Create and insert rooms
            Room room1 = new Room("LAB-A1");
            Room room2 = new Room("LAB-B2");
            roomService.create(room1);
            roomService.create(room2);
            System.out.println("Rooms created successfully.");

            // Create and insert equipment
            Equipment equipment1 = new Equipment("EQ-123", new Date(), roomService.findById(1));
            Equipment equipment2 = new Equipment("EQ-124", new Date(), roomService.findById(2));
            equipmentService.create(equipment1);
            equipmentService.create(equipment2);
            System.out.println("Equipment created successfully.\n");

            // Display all rooms and their equipment
            System.out.println("=== Rooms and Equipment ===");
            for (Room room : roomService.findAll()) {
                System.out.println("Room: " + room.getRoomCode());
                if (room.getEquipmentList() != null && !room.getEquipmentList().isEmpty()) {
                    for (Equipment equipment : room.getEquipmentList()) {
                        System.out.println("  Equipment: " + equipment.getReference());
                    }
                } else {
                    System.out.println("  No equipment assigned");
                }
            }

            // Use the findEquipmentByPurchaseDateRange method
            Date startDate = new Date(110, 0, 1); // January 1, 2010
            Date endDate = new Date(); // Current date
            System.out.println("\n=== Equipment purchased between " + startDate + " and " + endDate + " ===");
            for (Equipment equipment : equipmentService.findEquipmentByPurchaseDateRange(startDate, endDate)) {
                System.out.println(equipment.getReference() + " purchased on " + equipment.getPurchaseDate());
            }
            
        } catch (Exception e) {
            System.err.println("An error occurred during testing: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

