// Car.java
package AbstractFactory;

public class Car implements Transport {
    @Override
    public void drive() {
        System.out.println("Driving a car...");
    }
}
