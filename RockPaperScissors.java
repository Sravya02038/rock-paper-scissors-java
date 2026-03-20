
import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String[] choices = {"rock", "paper", "scissors"};
        String playAgain;

        do {
            System.out.println("\n Rock Paper Scissors");
            System.out.print("Enter rock, paper, or scissors: ");
            String user = sc.nextLine().toLowerCase();

            String computer = choices[rand.nextInt(3)];
            System.out.println("Computer chose: " + computer);

            if (user.equals(computer)) {
                System.out.println("It's a draw!");
            } 
            else if (
                (user.equals("rock") && computer.equals("scissors")) ||
                (user.equals("paper") && computer.equals("rock")) ||
                (user.equals("scissors") && computer.equals("paper"))
            ) {
                System.out.println(" You win!");
            } 
            else if (
                user.equals("rock") || 
                user.equals("paper") || 
                user.equals("scissors")
            ) {
                System.out.println(" You lose!");
            } 
            else {
                System.out.println("Invalid input!");
            }

            // Ask to play again
            System.out.print("Play again? (yes/no): ");
            playAgain = sc.nextLine().toLowerCase();

        } while (playAgain.equals("yes"));

        System.out.println("Thanks for playing!");
        sc.close();
    }
}

