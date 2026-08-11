import java.util.Scanner;
import java.util.Random;

public class CarGame {

    // Car class
    static class Car {
        String name;
        int speed;
        int distance;

        Car(String name) {
            this.name = name;
            this.speed = 0;
            this.distance = 0;
        }

        // Method to accelerate the car
        void accelerate() {
            speed += 10;
            distance += speed;
        }

        // Method to slow down the car
        void brake() {
            speed -= 10;

            if (speed < 0) {
                speed = 0;
            }

            distance += speed;
        }

        // Display car information
        void showStatus() {
            System.out.println(name + " | Speed: "
                    + speed + " km/h | Distance: "
                    + distance + " m");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        Car playerCar = new Car("Your Car");

        int winningDistance = 500;

        System.out.println("================================");
        System.out.println("       🚗 JAVA CAR RACING 🚗");
        System.out.println("================================");

        System.out.println("Reach 500 meters to win!");
        System.out.println();
        System.out.println("1. Accelerate");
        System.out.println("2. Brake");
        System.out.println("3. Show Status");
        System.out.println("4. Quit");

        while (playerCar.distance < winningDistance) {

            System.out.println();
            System.out.print("Choose an action: ");
            int choice = input.nextInt();

            if (choice == 1) {

                playerCar.accelerate();

                // Random bonus
                int bonus = random.nextInt(10);

                playerCar.distance += bonus;

                System.out.println("🏎️ You accelerated!");
                System.out.println("Bonus distance: " + bonus + " m");

            } else if (choice == 2) {

                playerCar.brake();

                System.out.println("🛑 You pressed the brake!");

            } else if (choice == 3) {

                playerCar.showStatus();

            } else if (choice == 4) {

                System.out.println("Thanks for playing!");
                break;

            } else {

                System.out.println("❌ Invalid choice!");
            }

            playerCar.showStatus();
        }

        if (playerCar.distance >= winningDistance) {
            System.out.println();
            System.out.println("🏆🏆🏆 YOU WIN! 🏆🏆🏆");
            System.out.println("Congratulations!");
        }

        input.close();
    }
}
