class Vehicle {
    protected String model;
    protected double baseDailyRate;

    Vehicle(String model, double baseDailyRate) {
        this.model = model;
        this.baseDailyRate = baseDailyRate;
    }

    double calculateRent(int days) {
        return baseDailyRate * days;
    }
}

class Car extends Vehicle {
    Car(String model, double baseDailyRate) {
        super(model, baseDailyRate);
    }

    @Override
    double calculateRent(int days) {
        double standardRent = super.calculateRent(days);
        double insuranceFee = 15.0 * days;
        return standardRent + insuranceFee;
    }
}

class LuxuryCar extends Car {
    LuxuryCar(String model, double baseDailyRate) {
        super(model, baseDailyRate);
    }

    @Override
    double calculateRent(int days) {
        // Reuses Car's calculation (which already uses Vehicle's base calculation)
        double carRent = super.calculateRent(days);
        double chauffeurFee = 50.0 * days;
        return carRent + chauffeurFee;
    }
}

public class VehicleRentalDemo {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Vehicle("Utility Van", 40.0),
            new Car("Toyota Corolla", 55.0),
            new LuxuryCar("Mercedes S-Class", 140.0)
        };

        int days = 3;
        for (Vehicle v : fleet) {
            System.out.println(v.model + " (" + days + " days): $" + v.calculateRent(days));
        }
    }
}