class Vehicle {
    String brand;
    int speed;

    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public void printDetails() {
        System.out.println("Brand: " + brand + ", Speed: " + speed);
    }
}

class Car extends Vehicle {
    public Car(String brand, int speed) {
        super(brand, speed);
    }
}


class Bike extends Vehicle {
    public Bike(String brand, int speed) {
        super(brand, speed);
    }
}

public class incapsulation1{
    public static void main(String[] args) {
        Car car = new Car("Toyota", 120);
        Bike bike = new Bike("Yamaha", 80);

        car.printDetails();
        bike.printDetails();
    }
}