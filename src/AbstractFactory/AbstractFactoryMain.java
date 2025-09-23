// AbstractFactoryMain.java
package AbstractFactory;

public class AbstractFactoryMain {
    public static void main(String[] args) {
        System.out.println("=== Abstract Factory Demo ===");

        TransportFactory urbanFactory = new UrbanTransportFactory();
        Transport urbanCar = urbanFactory.createCar();
        Transport urbanBus = urbanFactory.createBus();
        urbanCar.drive();
        urbanBus.drive();

        TransportFactory ruralFactory = new RuralTransportFactory();
        Transport ruralCar = ruralFactory.createCar();
        Transport ruralBus = ruralFactory.createBus();
        ruralCar.drive();
        ruralBus.drive();
    }
}
