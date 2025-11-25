package vehicleRentalSystem;


public class Car extends Vehicle {

    public Car(String vehicleId, String brand, double dailyRate) {
        super(vehicleId, brand, dailyRate);
    }

    @Override
    public double calculateRentalCost(int days) {
        return getDailyRate() * days;
    }

    @Override
    public void displayVehicle() {
        System.out.println(
            "Car: " + getVehicleId() + 
            " | " + getName() + 
            " | Rs." + getDailyRate()
        );
    }

	@Override
	public void rent(int days) {
		// TODO Auto-generated method stub
		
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

