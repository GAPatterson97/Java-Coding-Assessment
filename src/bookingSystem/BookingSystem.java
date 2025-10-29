package bookingSystem;

import java.util.concurrent.*;

class Passenger {
    String name;
    public Passenger(String name) {
        this.name = name;
    }
}

class Driver {
    String name;
    public Driver(String name) {
        this.name = name;
    }
}

class Ride {
    Passenger passenger;
    Driver driver;

    public Ride(Passenger passenger, Driver driver) {
        this.passenger = passenger;
        this.driver = driver;
    }

    public void startRide() {
        System.out.println("Ride started: " + passenger.name + " with driver " + driver.name);
    }

    public void endRide() {
        System.out.println("Ride ended: " + passenger.name + " with driver " + driver.name);
    }
}

class RideBookingSystem {
    private final BlockingQueue<Driver> availableDrivers = new LinkedBlockingQueue<>();

    public void addDriver(Driver driver) {
        availableDrivers.offer(driver);
    }

    public void requestRide(Passenger passenger) {
        try {
            Driver driver = availableDrivers.take();
            Ride ride = new Ride(passenger, driver);
            ride.startRide();

            Thread.sleep(1000);

            ride.endRide();
            availableDrivers.offer(driver);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Ride interrupted for " + passenger.name);
        }
    }
}

class Main {
    public static void main(String[] args) {
        RideBookingSystem booking = new RideBookingSystem();

        booking.addDriver(new Driver("Alice"));
        booking.addDriver(new Driver("Bob"));

        Runnable rideTask = () -> {
            String passengerName = Thread.currentThread().getName();
            Passenger p = new Passenger(passengerName);
            booking.requestRide(p);
        };

        Thread t1 = new Thread(rideTask, "John");
        Thread t2 = new Thread(rideTask, "Emma");
        Thread t3 = new Thread(rideTask, "Mike");
        Thread t4 = new Thread(rideTask, "Sara");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}