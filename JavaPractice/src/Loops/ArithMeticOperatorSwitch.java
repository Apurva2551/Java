package Loops;

import java.util.Scanner;

public class ArithMeticOperatorSwitch {
    public static void main(String[] args) {


    int a = 0;
    int b = 0;
    int c = 0;
    String choice = "";

    Scanner sc = new Scanner(System.in);

        do

    {

        System.out.println("Enter a = ");
        a = sc.nextInt();

        System.out.println("Enter b = ");
        b = sc.nextInt();

        String operations = "";
        System.out.println("Enter Operation (add/sub/mult/div)");
        operations = sc.next();

        switch(operations) {

            case "add" :
                c = a + b;
                System.out.println("Addition = "+c);
                break;

            case "sub":
                c = a - b;
                System.out.println("Substraction = "+c);
                break;

            case "mult":
                c = a * b;
                System.out.println("Multiplication = "+c);
                break;

            case "div":
                c = a / b;
                System.out.println("Division = "+c);
                break;


        }
        System.out.println("Do you want to continue (y/n) ");
        choice = sc.next();

    }   while (choice.equalsIgnoreCase("y"));
        //while (!choice.equalsIgnoreCase("n"));
    }
}
