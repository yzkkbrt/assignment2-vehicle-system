# Vehicle Management System

## Project Overview
A Java console program that manages a car, a motorcycle, a truck and their drivers.

- **Inheritance:** Car, Motorcycle and Truck extend Vehicle.
- **Abstraction:** Vehicle is abstract and declares startEngine() and stopEngine().
- **Association:** each Vehicle keeps a reference to a Driver. One Driver can be shared by several vehicles (aggregation). The assignment also calls this composition, but the Driver here is created separately and can exist without a vehicle.

## Class Hierarchy
- `Vehicle` (abstract superclass): brand, year, driver
  - `Car`: doors, fuelType
  - `Motorcycle`: hasSidecar
  - `Truck`: capacity, numAxles

Each subclass overrides `startEngine()` and `stopEngine()` to print its own message.

### Access Modifiers
- `private`: fields used only inside their own class (driver, doors, fuelType, etc.)
- `protected`: brand and year, so subclasses can use them
- `public`: constructors and methods called from Main
- default (no modifier): not used in this project; it would allow access only within the same package

## How to Compile and Run
```
cd src
javac *.java
java Main
```

## Screenshots
![Program output](docs/screenshots/output.png)

## Reflection
Inheritance made the design simpler. I wrote brand, year and displayInfo() only once in Vehicle, and Car, Motorcycle and Truck got them automatically. Each subclass calls super(brand, year), so I did not repeat that code. Method overriding let every vehicle start and stop its engine in its own way. In Main, one loop calls the same methods for all vehicles, but each one prints its own message.

The hardest part for me was understanding the keywords. At first I did not know where to write abstract: it belongs to methods without a body, not to the constructor or displayInfo(). I used protected for brand and year so that subclasses can use them. All my classes are in the same package, so default access would also work here, and the difference between them was not easy to see.