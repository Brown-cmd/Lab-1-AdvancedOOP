public class Bus extends Vehicle implements Automobile {

    public Bus(String brand, String color) {
        super(brand, color);
    }

    @Override
    public void accelerate() {
        System.out.println("Bus (" + color + " " + brand + ") is accelerating slowly.");
    }

    @Override
    public void stop() {
        System.out.println("Bus (" + color + " " + brand + ") applies air brakes to stop.");
    }

    @Override
    public void gas() {
        System.out.println("Filling Bus (" + color + " " + brand + ") with diesel.");
    }

    @Override
    public void honk() {
        System.out.println("Bus (" + color + " " + brand + ") honks: Honk honk!");
    }
    

    @Override
    public void turn(String direction) {
        System.out.println("(" + color + " " + brand + ") turns " + direction + ".");
    }
}
