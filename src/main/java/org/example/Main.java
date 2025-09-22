
package org.example;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String choice;
        System.out.println("Welcome to the Calculator");
        while(true) {
            System.out.println("Enter a number : ");
            double a = sc.nextInt();
            System.out.println("Enter a operator( + , - , * , / ): ");
            char ch = sc.next().charAt(0);
            System.out.println("Enter a number : ");
            double b = sc.nextInt();
            double result = 0;
            boolean valid = true;


            switch (ch) {
                case '+': result = a+b; break;
                case '-': result = a-b; break;
                case '*': result = a*b; break;
                case '/':
                    try {
                        result= a/b;
                    } catch (ArithmeticException e) {
                        System.out.println(e.getMessage());
                        valid =  false;
                    }
                    break;
                default:
                    System.out.println("Invalid input");
                    valid =  false;
            }

            if(valid){
                System.out.println(result);
            }


            System.out.println("do you want to continue(yes/no) :  ");
            choice = sc.next();


            if(choice.equalsIgnoreCase("no")){
                System.out.println("calculator is close. Goodbye!");
                break;
            }
        }
    }
}