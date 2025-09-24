public class Car extends Vehicle {
    public Car(String vehicleNo) {
        super(vehicleNo, VehicleType.CAR);
    }
    
    @Override
    public SpotType getRequiredSpotType() {
        return SpotType.MEDIUM;
    }
}
