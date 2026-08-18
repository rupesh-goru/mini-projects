package com.tester;

import com.model.Driver;
import com.service.Travel;

public class Test {
    public static void main(String[] args) {
        Driver driver1 = new Driver(1, "G Rupesh", "Car",5012);
        System.out.println(driver1);

        Travel travel = new Travel();
        boolean travelCarDriver = travel.isCarDriver(driver1);
        System.out.println(travelCarDriver);

        Driver [] drivers = new Driver[6];
        drivers[0] = new Driver(2, "Sahithi", "Car",6969.36);
        drivers[1] = new Driver(3, "Sravani", "Bus",8969.258);
        drivers[2] = new Driver(4, "Preethi", "Lorry",965.25);
        drivers[3] = new Driver(5, "Trisha", "Auto",69.69);
        drivers[4] = new Driver(6, "Sarah", "Car",79.69);
        drivers[5] = new Driver(7, "Vinetia Francis", "Car",869.69);
        String message = travel.retriveByDriverId(drivers, 7);
        System.out.println(message);

        int countOfDrivers = travel.retriveCountOfDriver(drivers, "cAr");
        System.out.println(countOfDrivers);

        Driver[] retrivedDrivers = travel.retriveDrivers(drivers, "CaR");
        for (Driver driver : retrivedDrivers) {
            System.out.println(driver);
        }
        System.out.println("======================================================================================");
        Driver maximumDistanceTravelledByDriver = travel.retriveMaximumDistanceTravelledByDriver(drivers);
        System.out.println(maximumDistanceTravelledByDriver);
    }
}
