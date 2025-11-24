package vehicleRentalSystem;



public abstract  class Truck extends Vehicle {
	

		private String brand;
		private String pricePerDay;

		public Truck(String vehicleId, String name, double dailyRate) {
			super(vehicleId, name, dailyRate);
		}



		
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
		        System.out.println("Truck: " + vehicleId + " | " + brand + " | Rs." + pricePerDay);
		    }
		}
	
