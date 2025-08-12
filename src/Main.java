import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Random random = new Random(); //This generates a random number for the user
        Scanner scanner = new Scanner(System.in); //This lets the user type a response and stores it

        //Dice Game Program
        System.out.println("Pick a number between 1-6: ");
        int usersNumber = scanner.nextInt();

        int number;

        number = random.nextInt(1, 7); //This generates a number between 1-6

        System.out.println("\nThe winning number is " + number + ".");

        //If the user guesses the correct number generated, this prints
        if (usersNumber == number){
            System.out.println("Congrats! You won.");
        }
        //If not, this prints
        else {
            System.out.println("\nYou lost");
        }

        scanner.close();

    }
}