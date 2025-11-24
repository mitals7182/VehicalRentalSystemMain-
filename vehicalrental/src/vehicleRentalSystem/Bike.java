package vehicleRentalSystem;



public abstract  class Bike extends Vehicle {
	

		private String brand;
		private String pricePerDay;

		public Bike(String vehicleId, String name, double dailyRate) {
			super(vehicleId, name, dailyRate);
		}



		@Override
		public double calculateRentalCost(int days) {
			// TODO Auto-generated method stub
			return getDailyRate() * days ; 
		}
		@Override
		public void rent(int days) {
			// TODO Auto-generated method stub
			
		}



		@Override
		public void returnVehicle() {
			// TODO Auto-generated method stub
			
		}



		@Override
		public String toString() {
			return "Bike []";
		}

		 @Override
		    public void displayVehicle() {
		        System.out.println("Bike: " + vehicleId + " | " + brand + " | Rs." + pricePerDay);
		    }
		}
	
 

