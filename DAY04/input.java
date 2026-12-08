import java.util.Scanner;

public class input {
    static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value of integer : ");
        int num1 = sc.nextInt();

        System.out.println("Enter the value float : ");
        float num2 = sc.nextFloat();

        System.out.println("Enter the value of double : ");
        double num3 = sc.nextDouble();

        System.out.println("Enter the vlaue of boolean : ");
        boolean num4 = sc.nextBoolean();

        System.out.println("Enter the short : ");
        short num5 = sc.nextShort();

        System.out.println("int : " + num1);
        System.out.println("float : " + num2);
        System.out.println("double : " + num3);
        System.out.println("boolean : " + num4);
        System.out.println("short : 1" + num5);

        sc.close();
        
    }
    
}
