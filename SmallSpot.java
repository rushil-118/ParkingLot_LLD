public class SmallSpot extends ParkingSpot {
    public SmallSpot(String slotId, double baseRate) {
        super(slotId, SpotType.SMALL, baseRate);
    }
    
    @Override
    public double getDistance(Gate gate) {
        return distances.getOrDefault(gate.getGateId(), Double.MAX_VALUE);
    }
}
