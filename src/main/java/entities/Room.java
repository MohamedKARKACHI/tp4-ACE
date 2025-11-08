package entities;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int roomId;
    
    @Column(name = "room_code", nullable = false, unique = true, length = 50)
    private String roomCode;

    @OneToMany(mappedBy = "room", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Equipment> equipmentList;

    // Default constructor
    public Room() {
        this.equipmentList = new ArrayList<>();
    }

    // Constructor with room code
    public Room(String roomCode) {
        this();
        this.roomCode = roomCode;
    }

    // Getters and Setters
    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public String getRoomCode() {
        return roomCode;
    }

    public void setRoomCode(String roomCode) {
        this.roomCode = roomCode;
    }

    public List<Equipment> getEquipmentList() {
        return equipmentList;
    }

    public void setEquipmentList(List<Equipment> equipmentList) {
        this.equipmentList = equipmentList;
    }

    // Helper method to add equipment
    public void addEquipment(Equipment equipment) {
        if (equipment != null) {
            equipmentList.add(equipment);
            equipment.setRoom(this);
        }
    }

    // Helper method to remove equipment
    public void removeEquipment(Equipment equipment) {
        if (equipment != null) {
            equipmentList.remove(equipment);
            equipment.setRoom(null);
        }
    }

    @Override
    public String toString() {
        return "Room{" +
                "roomId=" + roomId +
                ", roomCode='" + roomCode + '\'' +
                ", equipmentCount=" + (equipmentList != null ? equipmentList.size() : 0) +
                '}';
    }
}

