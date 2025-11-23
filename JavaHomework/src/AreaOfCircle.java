import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args)
    {
        int r;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter r = ");
        r = sc.nextInt();
        double area = Math.PI*r*r;
        System.out.println("Area of Circle = "+area);
    }
}
