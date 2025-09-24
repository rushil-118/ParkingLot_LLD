public class Bus extends Vehicle {
    public Bus(String vehicleNo) {
        super(vehicleNo, VehicleType.BUS);
    }
    
    @Override
    public SpotType getRequiredSpotType() {
        return SpotType.LARGE;
    }
}
