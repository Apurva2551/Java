package Loops;

public class Fibonacci {

    public static void main(String[] args) {

        int a =0;
        int b = 1;
        int n = 6 ;
        int sum = 0 ;

        for (int i = 3; i<=n; i++ )
        {
            sum = a+b;
            System.out.println(" "+sum);
            a = b;
            b = sum;


        }





    }


}
