import java.util.Scanner;
public class treasurehunt {
    public static void main(String[] args) {
        int health = 100;
        int coins = 0;
        boolean gameOver = false;
        Scanner sc = new Scanner(System.in);
        System.out.println("treasureland");
        System.out.println("Starting health" + health);
        System.out.println("Starting coins" + coins);
        while (!gameOver) {
            System.out.println("1.fight-20 health,+coins");
            System.out.println("2.Search-10 health,+20");
            System.out.println("3.rest +15 health,-5coins");
            System.out.println("4.check status");
            System.out.println("5.quit");
            System.out.println("Enter you choice:");
            int choice = sc.nextInt();
            if (choice == 1) {
                health -= 20;
                coins += 10;
                System.out.println("you win");
            } else if (choice == 2) {
                health -= 10;
                coins += 20;
                System.out.println("you got some coins");
            } else if (choice == 3) {
                health += 15;
                coins -= 5;
                System.out.println("you gained health");
            } else if (choice == 4) {
                System.out.println("check status");
            } else if (choice == 5) {
                System.out.println("gameOver");
            }
            {
            System.out.println("invalid choice");
            if(coins >= 100) ;
            System.out.println("you won the game,gameOver");}
            gameOver=true;
            {
            System.out.println("you have no health ,gameOver");
            }
            sc.close();
        }
    }
}