import java.util.*;

public class ParkingLot {
    private static ParkingLot instance;
    private List<ParkingSpot> spots;
    private List<Gate> gates;
   
    
    private ParkingLot() {
        this.spots = new ArrayList<>();
        this.gates = new ArrayList<>();
    }
    
    public static ParkingLot getInstance() {
        if (instance == null) {
            synchronized (ParkingLot.class) {
                if (instance == null) {
                    instance = new ParkingLot();
                }
            }
        }
        return instance;
    }
    
    public void addSpot(ParkingSpot spot) {
        spots.add(spot);
    }
    
    public void addGate(Gate gate) {
        gates.add(gate);
    }
    
    public List<ParkingSpot> getAllSpots() {
        return new ArrayList<>(spots);
    }
    
    public List<Gate> getGates() {
        return new ArrayList<>(gates);
    }
}
