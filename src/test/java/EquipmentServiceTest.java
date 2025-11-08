import entities.Equipment;
import entities.Room;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import services.EquipmentService;
import services.RoomService;

import java.util.Date;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Test class for EquipmentService
 * Tests CRUD operations and custom queries
 */
public class EquipmentServiceTest {

    private EquipmentService equipmentService;
    private Equipment equipment;
    private Room room;
    private RoomService roomService;

    @Before
    public void setUp() {
        equipmentService = new EquipmentService();
        roomService = new RoomService();
        room = new Room("TEST-ROOM-001");

        // Persist the room before using
        roomService.create(room);

        equipment = new Equipment();
        equipment.setReference("TEST-EQ-001");
        equipment.setPurchaseDate(new Date());
        equipment.setRoom(room);

        // Create and persist the equipment before each test
        equipmentService.create(equipment);
    }

    @After
    public void tearDown() {
        // Delete the equipment after each test if it exists
        Equipment foundEquipment = equipmentService.findById(equipment.getEquipmentId());
        if (foundEquipment != null) {
            equipmentService.delete(foundEquipment);
        }

        // Delete the room after each test if it exists
        Room foundRoom = roomService.findById(room.getRoomId());
        if (foundRoom != null) {
            roomService.delete(foundRoom);
        }
    }

    @Test
    public void testCreate() {
        assertNotNull("Equipment should have been created with an ID", equipment.getEquipmentId());
        assertTrue("Equipment ID should be greater than 0", equipment.getEquipmentId() > 0);
    }

    @Test
    public void testFindById() {
        Equipment foundEquipment = equipmentService.findById(equipment.getEquipmentId());
        assertNotNull("Equipment should be found", foundEquipment);
        assertEquals("Found equipment should match", equipment.getReference(), foundEquipment.getReference());
    }

    @Test
    public void testUpdate() {
        equipment.setReference("TEST-EQ-002"); // Modify the reference to test update
        boolean result = equipmentService.update(equipment);
        assertTrue("Equipment should be updated successfully", result);

        Equipment updatedEquipment = equipmentService.findById(equipment.getEquipmentId());
        assertEquals("Updated equipment reference should match", "TEST-EQ-002", updatedEquipment.getReference());
    }

    @Test
    public void testDelete() {
        boolean result = equipmentService.delete(equipment);
        assertTrue("Equipment should be deleted successfully", result);

        Equipment foundEquipment = equipmentService.findById(equipment.getEquipmentId());
        assertNull("Equipment should not be found after deletion", foundEquipment);
    }

    @Test
    public void testFindEquipmentByPurchaseDateRange() {
        List<Equipment> equipmentList = equipmentService.findEquipmentByPurchaseDateRange(
                new Date(System.currentTimeMillis() - 86400000), // Yesterday
                new Date() // Today
        );
        assertNotNull("Equipment list should not be null", equipmentList);
        assertTrue("Equipment list should contain at least one equipment", equipmentList.size() > 0);
    }

    @Test
    public void testFindAll() {
        List<Equipment> equipmentList = equipmentService.findAll();
        assertNotNull("Equipment list should not be null", equipmentList);
        assertTrue("Equipment list should contain at least one equipment", equipmentList.size() > 0);
    }
}

