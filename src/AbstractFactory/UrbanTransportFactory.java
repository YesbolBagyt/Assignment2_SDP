// UrbanTransportFactory.java
package AbstractFactory;

public class UrbanTransportFactory implements TransportFactory {
    @Override
    public Transport createCar() {
        return new Car();
    }

    @Override
    public Transport createBus() {
        return new Bus();
    }
}
