package com.codegnan.assignment16;
import java.util.Scanner;
public class Vehicle {
	String vehicleNo;
	String brand;
	double fuelConsumed;
	double distanceTravelled;
	
	Vehicle() {
		System.out.println(" GreenDrive Motors - Vehicle Mileage Tracker ");
		}
Vehicle(String vehicleNo, String brand, double fuelConsumed, double distanceTravelled) {
	this();
	this.vehicleNo = vehicleNo;
	this.brand = brand;
	this.fuelConsumed = fuelConsumed;
	this.distanceTravelled = distanceTravelled;
}
double calculateMileage() {
	if(this.fuelConsumed == 0)
		return 0;
	return this.distanceTravelled / this.fuelConsumed;
}
void displayVehcileDetails() {
	System.out.println("Vehicle Details: ");
	System.out.println("Vehicle No: "+ this.vehicleNo);
    System.out.println("Brand: "+this.brand);
    System.out.println("Fuel Consumed: " + this.fuelConsumed + " liters");
    System.out.println("Distance Travelled: "+this.distanceTravelled + "km");
    System.out.println("Mileage: " +this.calculateMileage() +"km/1");
}   
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String vehicleNo = sc.next();
        String brand = sc.next();
        double fuelConsumed = sc.nextDouble();
        double distanceTravelled = sc.nextDouble();

       
        Vehicle v = new Vehicle(vehicleNo, brand, fuelConsumed, distanceTravelled);

        v.displayVehcileDetails();
	}

}
