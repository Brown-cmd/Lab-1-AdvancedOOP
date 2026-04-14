public class SportsCar extends Vehicle implements Automobile {

    public SportsCar(String brand, String color) {
        super(brand, color);
    }

    @Override
    public void accelerate() {
        System.out.println("SportsCar (" + color + " " + brand + ") is accelerating rapidly with a roar.");
    }

    @Override
    public void stop() {
        System.out.println("SportsCar (" + color + " " + brand + ") uses high-performance brakes to stop.");
    }

    @Override
    public void gas() {
        System.out.println("Filling SportsCar (" + color + " " + brand + ") with premium gasoline.");
    }

    @Override
    public void turn(String direction) {
        System.out.println("SportsCar (" + color + " " + brand + ") sharply turns " + direction + ".");
    }

    @Override
    public void honk() {
        System.out.println("SportsCar (" + color + " " + brand + ") honks: Honk honk!");
    }
}
