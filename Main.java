public class Main {
    public static void main(String[] args) {
        
        Sedan mySedan = new Sedan("Toyota Fielder", "Maroon");
        
        System.out.println("\nMethod Overriding:");
        mySedan.accelerate(); 
        
        System.out.println("\nMethod Overloading:");
        mySedan.accelerate(120); 
        
        mySedan.stop();
        mySedan.gas();
        mySedan.honk();
        mySedan.turn("left");
    }
}
