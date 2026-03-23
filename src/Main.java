import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random rnd = new Random();
        Scanner in = new Scanner(System.in);
        String YN = "";
        boolean done = false;

        do {
            int die1 = 0, die2 = 1, crapsRoll = 0, point = 0;

            die1 = rnd.nextInt(6) + 1;
            die2 = rnd.nextInt(6) + 1;
            crapsRoll = die1 + die2;

            System.out.println("You rolled " + die1 + " and " + die2 + ". Your craps roll is " + crapsRoll);

            if (crapsRoll == 2 || crapsRoll == 3 || crapsRoll == 12) {System.out.println("You crapped out, you lose!");
            }
            else if (crapsRoll == 7 || crapsRoll == 11) {
                System.out.println("You rolled a natural, You win!");
            }
            else {
                point = crapsRoll;
                System.out.println("You rolled a point! It is " + point);

                do {
                    die1 = rnd.nextInt(6) + 1;
                    die2 = rnd.nextInt(6) + 1;
                    crapsRoll = die1 + die2;

                    System.out.println("You rolled " + die1 + " and " + die2 + ". Your craps roll is " + crapsRoll);

                    if (crapsRoll == point) {
                        System.out.println("You rolled the point, " + point + ". You win!");
                    } else if (crapsRoll == 7) {
                        System.out.println("You lose!");
                    }
                } while (crapsRoll != 7 && crapsRoll != point);
            }
                do {
                    System.out.print("Play again? [YN]: ");
                    YN = in.nextLine();
                    if (YN.equalsIgnoreCase("Y") || YN.equalsIgnoreCase("N")) {
                        done = true;
                    } else {
                        System.out.println("Invalid input. Please enter [YN]");
                    }
                } while (!done);
        } while (!YN.equalsIgnoreCase("N")) ;
    }
}