public class LargeSpot extends ParkingSpot {
    public LargeSpot(String slotId, double baseRate) {
        super(slotId, SpotType.LARGE, baseRate);
    }
    
    @Override
    public double getDistance(Gate gate) {
        return distances.getOrDefault(gate.getGateId(), Double.MAX_VALUE);
    }
}
