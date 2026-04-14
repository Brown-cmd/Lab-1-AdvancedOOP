public class Motorcycle extends Vehicle implements Automobile {

    public Motorcycle(String brand, String color) {
        super(brand, color);
    }

    @Override
    public void accelerate() {
        System.out.println("Motorcycle (" + color + " " + brand + ") is accelerating quickly.");
    }

    @Override
    public void stop() {
        System.out.println("Motorcycle (" + color + " " + brand + ") uses hand and foot brakes to stop.");
    }

    @Override
    public void gas() {
        System.out.println("Filling Motorcycle (" + color + " " + brand + ") with petrol.");
    }

    @Override
    public void honk() {
        System.out.println("Motorcycle (" + color + " " + brand + ") honks: Honk honk!");
    }
    

    @Override
    public void turn(String direction) {
        System.out.println("(" + color + " " + brand + ") turns " + direction + ".");
    }
}
