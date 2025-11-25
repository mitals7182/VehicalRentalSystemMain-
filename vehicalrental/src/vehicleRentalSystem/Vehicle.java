package vehicleRentalSystem;

public abstract class Vehicle implements rentable {

    protected String vehicleId;
    private String name;
    private double dailyRate;
    private boolean isAvailable;

    public Vehicle(String vehicleId, String name, double dailyRate) {
        this.vehicleId = vehicleId;
        this.name = name;
        this.dailyRate = dailyRate;
        this.isAvailable = true;
    }

    // Getters
    public String getVehicleId() {
        return vehicleId;
    }

    public String getName() {
        return name;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // Setters
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    // Display
    public void displayVehicle() {
        System.out.println(
                vehicleId + " | " + name + " | Rs." + dailyRate + "/day | " +
                (isAvailable ? "Available" : "Rented")
        );
    }

    // Abstract method
    public abstract double calculateRentalCost(int days);

	public void rent(int days) {
		// TODO Auto-generated method stub
		
	}
}

