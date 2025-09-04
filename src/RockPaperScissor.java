import java.util.Random;
import java.util.Scanner;

class RandomDecider {
    String choiceArray[] = {"rock", "paper", "scissors"};
    Random random = new Random();

    public String choose() {
        int index = random.nextInt(choiceArray.length);
        return choiceArray[index];
    }
}

class Result {
    public String game(String choice) {
        RandomDecider decide = new RandomDecider();
        String result = decide.choose().trim().toLowerCase();
        choice = choice.trim().toLowerCase();

        System.out.println("You chose: " + choice);
        System.out.println("Computer chose: " + result);

        if (choice.equals(result)) {
            return "It's a tie!";
        }

        if (
                (choice.equals("rock") && result.equals("scissors")) ||
                        (choice.equals("scissors") && result.equals("paper")) ||
                        (choice.equals("paper") && result.equals("rock"))
        ) {
            return "You win!";
        } else {
            return "Computer wins!";
        }
    }
}

public class RockPaperScissor {
    public static void main(String[] args) {
        String choice;
        boolean nextGame = true;
        Scanner userChoice = new Scanner(System.in);


        while (nextGame) {
            Result gameOn = new Result();


            System.out.println("Enter a choice between rock, paper or scissors:");
            choice = userChoice.nextLine();
            String outcome = gameOn.game(choice);


            System.out.println(outcome);

            System.out.println("would you love to continue? (yes/no):");
            String answer = userChoice.nextLine().trim().toLowerCase();

            if (!answer.equals("yes")) {
                nextGame = false;
            }
        }

        System.out.println("Thanks for playing!");
        userChoice.close();
    }
}
