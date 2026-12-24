public abstract class Vehicle {
    protected String brand;
    protected int year;
    public abstract void startEngine();
    public abstract void stopEngine();

    public Vehicle(String brand, int year){
        this.brand = brand;
        this.year = year;
    }

    public void displayInfo(){
        System.out.println("Brand: " + brand + ", " + "year: " + year);
    }
}