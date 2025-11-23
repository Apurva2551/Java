package Loops;

import java.util.Scanner;

public class Factorial1 {
    public static void main(String[] args) {

        int n;
        int mult = 1;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number = ");
        n = sc.nextInt();
        int i = n;
        while (i >= 1)
        {

                mult = mult * i ;
                i--;
        }
        System.out.println("Factorial = "+mult);
        }
    }

