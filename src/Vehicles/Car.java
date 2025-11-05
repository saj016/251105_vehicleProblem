package Vehicles;

public class Car extends Vehicle implements Honk {
    @Override
    public void drive() {
        System.out.println("Vehicles.Car driving");
    }

    @Override
    public void honk() {
        System.out.println("Vehicles.Car is honking!");
    }
}
