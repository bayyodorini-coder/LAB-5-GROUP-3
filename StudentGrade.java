import java.util.Scanner;
public class StudentGrade {
    public static char getGrade(int score) {
       if (score >= 70 && score <= 100) {
              return 'A';
       } else if (score >=60 && score <=69) {
                return 'B';
       } else if (score >=50 && score <=59) {
                return 'C';
       } else if ( score >=40 && score <=49) {
                return 'D';
       } else if (score >=0 && score <=39) {
                return 'F';
       }else {
                return 'X';
       }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the student's score (0-100): ");
        int score = scanner.nextInt();
        char grade = getGrade(score);
        if ( grade != 'X') {
            System.out.println("The student's grade is: " + grade);
        } else {
            System.out.println("Invalid score entered.");
        }
    }

}
