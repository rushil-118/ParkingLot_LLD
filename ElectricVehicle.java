public abstract class ElectricVehicle extends Vehicle {
    private boolean wantsCharging;
    
    public ElectricVehicle(String vehicleNo, VehicleType type) {
        super(vehicleNo, type);
        this.wantsCharging = false;
    }
    
    public boolean wantsCharging() {
        return wantsCharging;
    }
    
    public void setWantsCharging(boolean wantsCharging) {
        this.wantsCharging = wantsCharging;
    }
}
