public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 18.5, 3);

        Driver aliya = new Driver("Aliya", "AB12345");
        Driver timur = new Driver("Timur", "CD67890");

        car.setDriver(aliya);
        moto.setDriver(aliya);
        truck.setDriver(timur);

        Vehicle[] vehicles = {car, moto, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            v.displayDriver();
            System.out.println();
        }
    }
}