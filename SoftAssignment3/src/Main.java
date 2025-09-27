import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Choose vehicle (car/bike): ");
        String choice = sc.nextLine();

        Vehicle vehicle;

        if (choice.equalsIgnoreCase("car")) {
            vehicle = new Car();
        } else if (choice.equalsIgnoreCase("bike")) {
            Bicycle bike = new Bike();
            vehicle = new BikeAdapter(bike);
        } else {
            System.out.println("Unknown vehicle. Defaulting to car.");
            vehicle = new Car();
        }

        System.out.println("Starting test drive...");
        vehicle.drive();
        vehicle.honk();
        System.out.println("Test drive completed.");
    }
}
