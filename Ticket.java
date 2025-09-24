import java.time.Instant;
import java.util.UUID;

public class Ticket {
    private String ticketId;
    private String spotId;
    private Instant entryTime;
    private String vehicleNo;
    private VehicleType vehicleType;
    private String entryGateId;
    
    public Ticket(String spotId, String vehicleNo, VehicleType vehicleType, String entryGateId) {
        this.ticketId = UUID.randomUUID().toString();
        this.spotId = spotId;
        this.entryTime = Instant.now();
        this.vehicleNo = vehicleNo;
        this.vehicleType = vehicleType;
        this.entryGateId = entryGateId;
    }
    
    public String getTicketId() {
        return ticketId;
    }
    
    public String getSpotId() {
        return spotId;
    }
    
    public Instant getEntryTime() {
        return entryTime;
    }
    
    public String getVehicleNo() {
        return vehicleNo;
    }
    
    public VehicleType getVehicleType() {
        return vehicleType;
    }
    
    public String getEntryGateId() {
        return entryGateId;
    }
}
