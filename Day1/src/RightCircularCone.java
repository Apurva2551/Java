import java.util.Scanner;
class RightCircularCone {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double radius, height, volume;

        System.out.print("Enter radius: ");
        radius = input.nextDouble();

        System.out.print("Enter height: ");
        height = input.nextDouble();

        volume = (3.14 * radius * radius * height) / 3;

        System.out.println("Volume of cone = " + volume);
    }
        
    }
