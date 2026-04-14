public class Sedan extends Vehicle implements Automobile {

    public Sedan(String brand, String color) {
        super(brand, color);
    }

    @Override
    public void accelerate() {
        System.out.println("(" + color + " " + brand + ") is accelerating smoothly.");
    }

    public void accelerate(int speed) {
        System.out.println("(" + color + " " + brand + ") is accelerating to " + speed + " km/h.");
    }

    @Override
    public void stop() {
        System.out.println("(" + color + " " + brand + ") is stopping securely.");
    }

    @Override
    public void turn(String direction) {
        System.out.println("(" + color + " " + brand + ") turns " + direction + ".");
    }

    @Override
    public void gas() {
        System.out.println("Filling " + color + " " + brand + " with petrol.");
    }

    @Override
    public void honk() {
        System.out.println("Sedan (" + color + " " + brand + ") honks: Beep beep!");
    }
}
