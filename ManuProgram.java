import java.util.Scanner;
import java.time.Year;

public class ManuProgram {
    public static void main1(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do { 
            System.out.println("\n---MENU---");
            System.out.println("1. Say Hello");
            System.out.println("2. Exit");
            System.out.println("3: Exist");
            System.out.println("Enter your choice: ");
            choice = input.nextInt();
              switch (choice) {
                case 1:
                    sayHello();
                    break;
                case 2:
                    showYear();
                    break;
                case 3:
                    System.out.println("Existing program...");
                    break;
                    default:
                     System.out.println("Invalid choice. Please try again.");
              }
        } while (choice !=3);
    }
    static void sayHello() {
        System.out.println("Hello!");
    }
    static void showYear() {
        int year = Year.now().getValue();
        System.out.println("Current Year: " + year);
    }
    public static void main(String[] args) {
        showMenu();
    }
}
