import java.util.Map;
import java.util.HashMap;

public abstract class ParkingSpot {
    protected String spotId;
    protected SpotType spotType;
    protected double baseRate;
    protected Map<String, Double> distances;
    protected Vehicle currentVehicle;
    
    public ParkingSpot(String spotId, SpotType spotType, double baseRate) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.baseRate = baseRate;
        this.distances = new HashMap<>();
        this.currentVehicle = null;
    }
    
    public abstract double getDistance(Gate gate);
    
    public boolean park(Vehicle vehicle) {
        if (isAvailable()) {
            this.currentVehicle = vehicle;
            return true;
        }
        return false;
    }
    
    public void vacate() {
        this.currentVehicle = null;
    }
    
    public boolean isAvailable() {
        return currentVehicle == null;
    }
    
    public void setDistance(String gateId, double distance) {
        distances.put(gateId, distance);
    }
    
    public String getSpotId() {
        return spotId;
    }

    public SpotType getSpotType() {
        return spotType;
    }
    
    public double getBaseRate() {
        return baseRate;
    }
    
    public Vehicle getCurrentVehicle() {
        return currentVehicle;
    }
}
