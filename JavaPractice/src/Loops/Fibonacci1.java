package Loops;

import java.util.Scanner;

public class Fibonacci1 {

    public static void main(String[] args) {
        int a = 0;
        int b = 1;
        int n;
        int sum = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("enter n = ");
        n = sc.nextInt();

        for (int i = 3; i <= n; i++)
        {
            sum = a + b;
            System.out.println(sum);
            a = b;
            b = sum;
        }





        }
    }

