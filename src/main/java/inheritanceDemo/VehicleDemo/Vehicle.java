package inheritanceDemo.VehicleDemo;

//9. Write a Java program to create a vehicle class hierarchy. 
//The base class should be Vehicle, with subclasses Truck, Car and Motorcycle. 
//Each subclass should have properties such as make, model, year, and fuel type. 
//Implement methods for calculating fuel efficiency, distance traveled, and maximum speed.

public class Vehicle {
	
		private String make;
		private String model;
		private int year;
		private String fuelType;
		
		public String getMake() {
			return make;
		}
	
		public String getModel() {
			return model;
		}
	
		public int getYear() {
			return year;
		}
	
		public String getFuelType() {
			return fuelType;
		}
	
//	public void Mileage() {
//		System.out.println("vehicle's mileage");
//	}
//	
//	public void DistanceTravelled() {
//		System.out.println("vehicle's mileage");
//	}
//	
//	public void MaxSpeed() {
//		System.out.println("vehicle's mileage");
//	}

}
