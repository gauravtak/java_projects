package Project;

import java.util.Arrays;
import java.util.Scanner;

public class Calculator {

    public static double sum(double a, double b) {
        return a + b;
    }

    public static double mul(double a, double b) {
        return a * b;
    }

    public static double div(double a, double b) {
        return a / b;
    }

    public static double sub(double a, double b) {
        return a - b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose Your Operation: ");
        System.out.println("> add");
        System.out.println("> mul");
        System.out.println("> div");
        System.out.println("> sub");

        String op = scanner.nextLine();
        String[] opsArr = { "add", "sub", "mul", "div" };
        boolean exists = Arrays.asList(opsArr).contains(op);
        if (!exists) {
            System.out.println("That op does not exists mofo, choose something else dumbass");
            scanner.close();
            return;
        }
        System.out.println("User selected: " + op);

        System.out.println("enter first number: ");
        double firstNum = Double.valueOf(scanner.nextInt());

        System.out.println("enter second number: ");
        double secondNum = Double.valueOf(scanner.nextInt());

        double result = 0;
        switch (op) {
            case "add":
                result = sum(firstNum, secondNum);
                break;
            case "mul":
                result = mul(firstNum, secondNum);
                break;
            case "div":
                result = div(firstNum, secondNum);
                break;
            case "sub":
                result = sub(firstNum, secondNum);
                break;
            default:

        }

        System.out.println("the result is : " + result);
        scanner.close();

    }
}
