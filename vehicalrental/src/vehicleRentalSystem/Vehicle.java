package vehicleRentalSystem;

public abstract class Vehicle implements rentable {
	
	public abstract class vehicle implements rentable {
	    private String vehicleId;
	    private String name;
	    private double dailyRate;
	    private boolean isAvaliable;
	

public vehicle(String vehicleId, String name,double dailyRate ) {
	this.vehicleId = vehicleId;
	this.name =name;
	this.dailyRate = dailyRate;
	this.isAvaliable = true;
	}
	
	public abstract double CalculateRentalCost(int days);
	
}


	private boolean isAvaliable;
	private double dailyRate;
	private String name;
	protected String vehicleId;


public Vehicle(String vehicleId2, String name2, double dailyRate2) {
		// TODO Auto-generated constructor stub
	}


public String getVehicleId() {
	return VehicleId();
}


@Override
public String toString() {
	return "Vehicle [isAvaliable=" + isAvaliable + ", dailyRate=" + dailyRate + ", name=" + name + ", vehicleId="
			+ vehicleId + "]";
}


private String VehicleId() {
	// TODO Auto-generated method stub
	return null;
}


public void setVehicleId(String vehicleId) {
	this.vehicleId = vehicleId;
}


public String getName() {
	return name;
}


public void setName(String name) {
	this.name = name;
}


public double getDailyRate() {
	return dailyRate;
}


public void setDailyRate(double dailyRate) {
	this.dailyRate = dailyRate;
}


public boolean isAvaliable() {
	return isAvaliable;
}


public void setAvaliable(boolean isAvaliable) {
	this.isAvaliable = isAvaliable;
}
	public void displayVehicle() {
	        System.out.println(vehicleId + " | " + name + " | " + dailyRate + "/day | " + (isAvaliable() ? "Available" : "Rented"));
	}


	public void displayInfo() {
		// TODO Auto-generated method stub
		
	}


	public abstract double calculateRentalCost(int days);
}
