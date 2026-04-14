public abstract class Vehicle {
    protected String brand;
    protected String color;
    protected int year;

    public Vehicle(String brand, String color, int year) {
        this.brand = brand;
        this.color = color;
        this.year = year;
    }

    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();
    public abstract void honk();
}
