import java.util.Random;
import java.util.Scanner;

public class Guessinggame {
    static void main(String[] args) {
        Random random=new Random();
        int secret= random.nextInt(10)+1;
        Scanner scanner=new Scanner(System.in);
        int guess, attempts=0;
        while (true){
            System.out.println("Guess number (1-10): ");
            guess=scanner.nextInt();
            attempts++;
            if (guess==secret){
                System.out.println("correct! Attempts:"+attempts);
                break;
            }
        }
    }
}
