public class Main {
    public static void main(String[] args) {
        System.out.println("--- Advanced OOP Lab 1 ---");
        
        Sedan mySedan = new Sedan("Toyota Fielder", "Maroon");
        
        System.out.println("\n--- Demonstrating Method Overriding ---");
        mySedan.accelerate(); 
        
        System.out.println("\n--- Demonstrating Method Overloading ---");
        mySedan.accelerate(120); 
        
        mySedan.stop();
        mySedan.gas();
        mySedan.honk();
        mySedan.turn("left");
    }
}
