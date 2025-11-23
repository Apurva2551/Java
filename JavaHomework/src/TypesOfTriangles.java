import java.util.Scanner;

public class TypesOfTriangles {
    public static void main(String[] args) {
        int a ;
        int b;
        int c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a = ");
        a = sc.nextInt();
        System.out.println("Enter b = ");
        b = sc.nextInt();
        System.out.println("Enter c = ");
        c = sc.nextInt();
        if (a == b && b == c)
            System.out.println("It is Equilateral");
        else if(a!=b && b!=c && c!=a)
            System.out.println("It is Scalene");
        else if(a==90 || b==90 || c==90)
            System.out.println("It is Right Angle");
        else if((a==b & b!=c) || (b==c && c!=a) || (c==a && a!=b))
            System.out.println("It is Isosceles");

    }

}
