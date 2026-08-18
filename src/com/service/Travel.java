package com.service;

import com.model.Driver;

public class Travel {
    public boolean isCarDriver(Driver driver) {
        String category = driver.getCategory();
        boolean result = category.equalsIgnoreCase("Car");
        return  result;
    }
    public String retriveByDriverId(Driver[] drivers, int driverId) {
        for (Driver driver : drivers) {
            if (driver.getDriverId() == driverId) {
                return "Driver " + driver.getDriverName()
                        + " belongs to the " + driver.getCategory()
                        + " category and has traveled "
                        + driver.getTotalDistance() + " km so far.";            }
        }
        return "Not found!";
    }
    public int retriveCountOfDriver(Driver[] drivers, String category) {
        int count = 0;
        for (Driver driver : drivers) {
            if (driver.getCategory().equalsIgnoreCase(category)) {
                count++;
            }
        }
        return  count;
    }
   public Driver[] retriveDrivers(Driver[] drivers, String category) {
       int count = 0;
       for (Driver driver : drivers) {
           if (driver.getCategory().equalsIgnoreCase(category)) {
               count++;
           }
       }
        Driver[] result = new Driver[count];
       int index = 0;
       for (Driver driver : drivers) {
           if (driver.getCategory().equalsIgnoreCase(category)) {
               result[index] = driver;
               index++;
           }
       }
        return  result;
    }
    public Driver retriveMaximumDistanceTravelledByDriver(Driver[] drivers) {
        Driver maxDriver = drivers[0];
        for (Driver driver : drivers) {
            if(driver.getTotalDistance() > maxDriver.getTotalDistance()) {
                maxDriver = driver;
            }
        }
        return  maxDriver;
    }
}
