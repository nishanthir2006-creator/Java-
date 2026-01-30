package automobile;

public class Car {

    // Properties (Attributes)
    private String brand;
    private String model;
    private int year;

    // Constructor
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Method to display car info
    public void displayInfo() {
        System.out.println("Car: " + year + " " + brand + " " + model);
    }

    // Behavior method
    public void startEngine() {
        System.out.println(model + "'s engine is starting... Vroom!");
    }

    // ✅ MAIN METHOD (this clears the error)
    public static void main(String[] args) {

        Car car = new Car("Tesla", "Model S", 2024);

        car.displayInfo();
        car.startEngine();
    }
}