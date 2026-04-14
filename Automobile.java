public interface Automobile {

    int MIN_WHEELS = 2;
    int MIN_DOORS = 0;

    void accelerate();
    void stop();
    void gas();
    void honk();
    void turn(String direction);
}
