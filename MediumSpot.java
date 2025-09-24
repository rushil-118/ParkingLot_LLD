public class MediumSpot extends ParkingSpot {
    public MediumSpot(String slotId, double baseRate) {
        super(slotId, SpotType.MEDIUM, baseRate);
    }
    
    @Override
    public double getDistance(Gate gate) {
        return distances.getOrDefault(gate.getGateId(), Double.MAX_VALUE);
    }
}
