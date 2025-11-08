package entities;

import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name = "equipment")
@NamedNativeQuery(
    name = "findEquipmentByPurchaseDateRangeNative", 
    query = "SELECT * FROM equipment WHERE purchase_date BETWEEN :startDate AND :endDate", 
    resultClass = Equipment.class
)
@NamedQuery(
    name = "findEquipmentByPurchaseDateRange", 
    query = "FROM Equipment WHERE purchaseDate BETWEEN :startDate AND :endDate"
)
public class Equipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int equipmentId;
    
    @Column(name = "reference", nullable = false, unique = true)
    private String reference;

    @Temporal(TemporalType.DATE)
    @Column(name = "purchase_date")
    private Date purchaseDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id")
    private Room room;

    // Default constructor
    public Equipment() {
    }

    // Constructor with parameters
    public Equipment(String reference, Date purchaseDate, Room room) {
        this.reference = reference;
        this.purchaseDate = purchaseDate;
        this.room = room;
    }

    // Getters and Setters
    public int getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(int equipmentId) {
        this.equipmentId = equipmentId;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(Date purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    @Override
    public String toString() {
        return "Equipment{" +
                "equipmentId=" + equipmentId +
                ", reference='" + reference + '\'' +
                ", purchaseDate=" + purchaseDate +
                ", room=" + (room != null ? room.getRoomCode() : "null") +
                '}';
    }
}

