package vehicleRentalSystem;
public class Truck extends Vehicle {

    public Truck(String vehicleId, String brand, double dailyRate) {
        super(vehicleId, brand, dailyRate);
    }

    @Override
    public double calculateRentalCost(int days) {
        return getDailyRate() * days;
    }

    @Override
    public void displayVehicle() {
        System.out.println(
            "Truck: " + getVehicleId() + 
            " | " + getName() + 
            " | Rs." + getDailyRate()
        );
    }

	@Override
	public void returnvehicle() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void showRecord() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void returnVehicle() {
		// TODO Auto-generated method stub
		
	}
}

	
