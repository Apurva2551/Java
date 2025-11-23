package ControlString;

import java.util.Scanner;

public class Marks {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Marks ");
        int marks = sc.nextInt();

        if (marks < 35)
            System.out.println("fail");
        else if (marks >= 35 & marks < 50)
            System.out.println("Pass");
        else if (marks >= 50 & marks < 65)
            System.out.println("Second Class");
        else if (marks >= 65 & marks < 75)
            System.out.println("First Class");
        else if (marks >= 75)
            System.out.println("Distinction");
    }
}
