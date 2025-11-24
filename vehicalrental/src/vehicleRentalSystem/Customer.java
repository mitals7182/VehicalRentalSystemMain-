package vehicleRentalSystem;

public class Customer {

	private String name;
	private int customerId;
	private float mobileNo;
	private int age;
	
	
  public Customer(String name, int id, float contact, int age2) {
	
		this.name = name;
		this.customerId = id;
		this.mobileNo = contact;
		this.age = age2;
	}
 
  public Customer(String name2, String id, String contact, String age2) {
	// TODO Auto-generated constructor stub
}

  public void getdetails() {
}
  
  public String getName() {
	return name;
  }


  public void setName(String name) {
	this.name = name;
  }


  public int getCustomerId() {
	return customerId;
  }


  public void setCustomerId(int customerId) {
	this.customerId = customerId;
  }


  public float getMobileNo() {
	return mobileNo;
  }


  public void setMobileNo(float mobileNo) {
	this.mobileNo = mobileNo;
  }


  public int getAge() {
	return age;
  }


  public void setAge(int age) {
	this.age = age;
  }

  public void displayInfo() {
	// TODO Auto-generated method stub
	
  }

  public void displayCustomer() {
	// TODO Auto-generated method stub
	
  }

	}


