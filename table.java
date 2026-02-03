import java.util.Scanner;
public class table {
    public static void printTable(int number){
        for(int i=1; i<=12; i++ ){
            System.out.println(number + "X" + i + "=" +(number * i));
        }
    }
    public static void main(String[] args){
        Scanner object = new Scanner(System.in);
        System.out.println("enter a number:");
        int num = object.nextInt();
        //call method
        printTable(num);
    }
}
