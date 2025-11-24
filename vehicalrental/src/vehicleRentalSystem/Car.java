package vehicleRentalSystem;


public abstract  class Car extends Vehicle {
	

		private String brand;
		private String pricePerDay;

		public Car(String vehicleId2, String name2, double dailyRate2) {
		super(vehicleId2, name2, dailyRate2);
		// TODO Auto-generated constructor stub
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
		    public void displayVehicle() {
		        System.out.println("Car: " + vehicleId + " | " + brand + " | Rs." + pricePerDay);
		    }
		}
	

	


