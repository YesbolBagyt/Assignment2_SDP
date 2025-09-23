// BusFactory.java
package FactoryMethod;

public class BusFactory extends TransportFactory {
    @Override
    public Transport createTransport() {
        return new Bus();
    }
}
