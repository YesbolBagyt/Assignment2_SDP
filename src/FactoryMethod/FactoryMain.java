// FactoryMain.java
package FactoryMethod;

public class FactoryMain {
    public static void main(String[] args) {
        System.out.println("=== Factory Method Demo ===");

        TransportFactory carFactory = new CarFactory();
        Transport car = carFactory.createTransport();
        car.drive();

        TransportFactory busFactory = new BusFactory();
        Transport bus = busFactory.createTransport();
        bus.drive();
    }
}
