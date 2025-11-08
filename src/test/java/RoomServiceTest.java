import entities.Room;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import services.RoomService;

import java.util.List;

import static org.junit.Assert.*;

/**
 * Test class for RoomService
 * Tests CRUD operations for room management
 */
public class RoomServiceTest {

    private RoomService roomService;
    private Room room;

    @Before
    public void setUp() {
        roomService = new RoomService();
        room = new Room();
        room.setRoomCode("TEST-ROOM-A101"); // Example room code

        // Create and persist the room before each test
        roomService.create(room);
    }

    @After
    public void tearDown() {
        // Delete the room after each test if it exists
        Room foundRoom = roomService.findById(room.getRoomId());
        if (foundRoom != null) {
            roomService.delete(foundRoom);
        }
    }

    @Test
    public void testCreate() {
        assertNotNull("Room should have been created with an ID", room.getRoomId());
        assertTrue("Room ID should be greater than 0", room.getRoomId() > 0);
    }

    @Test
    public void testFindById() {
        Room foundRoom = roomService.findById(room.getRoomId());
        assertNotNull("Room should be found", foundRoom);
        assertEquals("Found room should match", room.getRoomCode(), foundRoom.getRoomCode());
    }

    @Test
    public void testUpdate() {
        room.setRoomCode("TEST-ROOM-B202"); // Modify the code to test update
        boolean result = roomService.update(room);
        assertTrue("Room should be updated successfully", result);

        Room updatedRoom = roomService.findById(room.getRoomId());
        assertEquals("Updated room code should match", "TEST-ROOM-B202", updatedRoom.getRoomCode());
    }

    @Test
    public void testDelete() {
        boolean result = roomService.delete(room);
        assertTrue("Room should be deleted successfully", result);

        Room foundRoom = roomService.findById(room.getRoomId());
        assertNull("Room should not be found after deletion", foundRoom);
    }

    @Test
    public void testFindAll() {
        List<Room> roomList = roomService.findAll();
        assertNotNull("Room list should not be null", roomList);
        assertTrue("Room list should contain at least one room", roomList.size() > 0);
    }
}

