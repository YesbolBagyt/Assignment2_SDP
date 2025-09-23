// Bus.java
package FactoryMethod;

public class Bus implements Transport {
    @Override
    public void drive() {
        System.out.println("Driving a bus...");
    }
}
