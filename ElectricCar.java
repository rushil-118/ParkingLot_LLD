public class ElectricCar extends ElectricVehicle {
    public ElectricCar(String vehicleNo) {
        super(vehicleNo, VehicleType.ELECTRIC_CAR);
    }
    
    @Override
    public SpotType getRequiredSpotType() {
        return SpotType.MEDIUM;
    }
}
