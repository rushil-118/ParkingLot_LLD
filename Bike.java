public class Bike extends Vehicle {
    public Bike(String vehicleNo) {
        super(vehicleNo, VehicleType.BIKE);
    }
    
    @Override
    public SpotType getRequiredSpotType() {
        return SpotType.SMALL;
    }
}
