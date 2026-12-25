// Abstract superclass with common data and behavior of all vehicles
public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // Null check: a vehicle may have no driver
    public void displayDriver() {
        if (driver == null) {
            System.out.println("No driver assigned");
        } else {
            driver.displayDriverInfo();
        }
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }
}
