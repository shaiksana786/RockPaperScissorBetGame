package game;

import java.util.Scanner;
import java.util.Random;

public class RockPaperScissorBetGame2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        double money = 100; // Starting balance
        System.out.println("🎮 Welcome to Rock-Paper-Scissors 💰 Money Game");
        System.out.println("You start with ₹" + money);
        System.out.println("1 = Rock, 2 = Paper, 3 = Scissors\n");

        while (money > 0) {
            System.out.println("Your balance: ₹" + money);
            System.out.print("Enter your bet amount (or 0 to quit): ");

            double bet;
            try {
                bet = sc.nextDouble();
            } catch (Exception e) {
                System.out.println("❌ Invalid input. Please enter a number.\n");
                sc.nextLine();
                continue;
            }

            if (bet == 0) {
                System.out.println("🚪 Exiting the game. Thanks for playing!");
                break;
            }

            if (bet > money || bet <= 0) {
                System.out.println("❌ Invalid bet. Bet must be positive and within your balance.\n");
                continue;
            }

            System.out.print("Choose your move (1=Rock, 2=Paper, 3=Scissors): ");
            int playerChoice;
            try {
                playerChoice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("❌ Invalid input. Please enter 1, 2, or 3.\n");
                sc.nextLine();
                continue;
            }

            if (playerChoice < 1 || playerChoice > 3) {
                System.out.println("❌ Invalid choice. Choose 1, 2, or 3.\n");
                continue;
            }

            int computerChoice = random.nextInt(3) + 1;

            String[] names = {"Rock", "Paper", "Scissors"};
            System.out.println("🤖 Computer chose: " + names[computerChoice - 1]);

            String result = checkWinner(playerChoice, computerChoice);

            if (result.equals("win")) {
                money += bet;
                System.out.println("✅ You win! Gained ₹" + bet + "\n");
            } else if (result.equals("lose")) {
                double loss = bet / 2;
                money -= loss;
                System.out.println("❌ You lost. ₹" + loss + " deducted.\n");
            } else {
                System.out.println("➖ It's a tie. No money lost.\n");
            }

            if (money <= 0) {
                System.out.println("💸 Game Over. You have ₹0 left. Better luck next time!");
                break;
            }
        }

        sc.close();
    }

    public static String checkWinner(int player, int computer) {
        if (player == computer) return "tie";
        if ((player == 1 && computer == 3) ||
            (player == 2 && computer == 1) ||
            (player == 3 && computer == 2)) {
            return "win";
        }
        return "lose";
    }
}