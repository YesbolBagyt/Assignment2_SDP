// RuralTransportFactory.java
package AbstractFactory;

public class RuralTransportFactory implements TransportFactory {
    @Override
    public Transport createCar() {
        return new Car();
    }

    @Override
    public Transport createBus() {
        return new Bus();
    }
}
