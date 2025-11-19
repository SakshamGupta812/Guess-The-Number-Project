import java.util.Random;
import java.util.Scanner;

public class Guess_the_number_Project {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand  = new Random();
        int user_input;
        int comp_input;
        int count = 0;
        int comp_wins=0;
        int user_wins = 0;
        System.out.print("Enter your name : ");
        String name = sc.nextLine();

        System.out.println("Welcome " + name);

        System.out.println("-->Game Rules");
        System.out.println("-------------------------------------------");
        System.out.println("Rule no 1 : " + " Guess the number under 100");
        System.out.println("Rule no 2 : " + " There is 5 match series between you and computer ");
        System.out.println("Rule no 3 : " + " If you win 3 games , you will win the series ");
        System.out.println("Rule no 4 : " + " If computer wins 3 games out of 5 then computer will win the series");
        System.out.println("Rule no 5 : " + " Number must be equals to 100 or either below to 100 ");
        System.out.println("-------------------------------------------");

        for (int i =0;i<5;i++) {

            System.out.print("Enter number plz : ");
            user_input = sc.nextInt();

            comp_input = rand.nextInt(100);

            if (user_input < comp_input) {
                System.out.println("_____________________________________");
                System.out.println("Computer wins!!");
                System.out.println("Your number is less than computer input");
                System.out.println("_____________________________________");
                System.out.println("Computer choice is : " + comp_input);
                count++;
                comp_wins++;
            } else if (user_input == comp_input) {
                System.out.println("_____________________________________");
                System.out.println("Congrats you win the match ");
                System.out.println("_____________________________________");
                count++;
                comp_wins++;
            } else if (comp_input < user_input) {
                System.out.println("_____________________________________");
                System.out.println("Computer wins!!");
                System.out.println("Your number is greater than computer input");
                System.out.println("_____________________________________");
                System.out.println("Computer choice is : " + comp_input);
                count++;
                comp_wins++;
            } else {
                System.out.println("Invalid Choice!");
                break;
            }
            System.out.println("_____________________________________");
            System.out.println("TOTAL MATCH PLAYED : " + count);
            System.out.println("COMPUTER WINS : " + comp_wins);
            System.out.println("USER WINS : " + user_wins);
            System.out.println("_____________________________________");
        }
        if (user_wins<comp_wins){
            System.out.println("_____________________________________");
            System.out.println("Computer wins the series");
            System.out.println("_____________________________________");
        } else if (comp_wins<user_wins) {
            System.out.println("_____________________________________");
            System.out.println("User win the series");
            System.out.println("_____________________________________");
        }
        else {
            System.out.println("_____________________________________");
            System.out.println("Series got tie!");
            System.out.println("_____________________________________");
        }
    }
}
