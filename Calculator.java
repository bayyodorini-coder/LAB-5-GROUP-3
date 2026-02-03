import java.util.Scanner;
    class Calculator {
        public static double calculate(double a, double b, char operator) {
            double result;
            Scanner number = new Scanner(System.in);
            System.out.println("Enter first number");
            double i = number.nextInt();
            System.out.println("Enter second number");
            double j = number.nextInt();
            System.out.println("Enter the operator(+,-,*,/)");
            char op = number.next().charAt(0);
            switch (op) {
                case '+':
                    result = a + b;
                    break;
                case '-':
                    result = a - b;
                    break;
                case '*':
                    result = a * b;
                    break;
                case '/':
                    if (b != 0) {
                        result = a / b;
                    } else {
                        System.out.println("Error, division by zero");
                        result = 0;
                    }
                    break;
                default:
                    System.out.println("Error: invard operator");
                    result = 0;
            }
            return result;
        }
    }



