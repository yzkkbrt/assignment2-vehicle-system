// A car: a Vehicle with doors and a fuel type
public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car (" + doors + " doors, " + fuelType + "): engine started");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car: engine stopped");
    }
}
