public class operators_01 {

    static void main() {

        // Arithmetic Operators

        int num1 = 10;
        int num2 = 20;

        System.out.println(num1 + num2);
        System.out.println(num1 - num2);
        System.out.println(num1 * num2);
        System.out.println(num1 / num2);
        System.out.println(num1 % num2);

        // Relational Operators

        System.out.println(num1 == num2);
        System.out.println(num1 != num2);
        System.out.println(num1 > num2);
        System.out.println(num1 < num2);
        System.out.println(num1 <= num2);
        System.out.println(num1 >= num2);

        // Logical Operator

        boolean num3 = true;
        boolean num4 = false;

        System.out.println(num3 && num4);
        System.out.println(num3 || num4);
        System.out.println(! num3 );

        // Assignment Operators

        int a = 100;

        System.out.println(a);
        System.out.println(a += 20);
        System.out.println(a -= 10);
        System.out.println(a *= 2);
        System.out.println(a /= 4);
        System.out.println(a %= 30);

        // Unary Operator

        int b = 5;

        System.out.println(+b); 
        System.out.println(-b); 
        System.out.println(++b); 
        System.out.println(b++); 
        System.out.println(--b); 
        System.out.println(b--); 
        System.out.println(b); 
  
    }
}
