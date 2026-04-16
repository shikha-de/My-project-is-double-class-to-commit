import java.util.*;
 class Calc {

public void subtract() 
{
    Scanner sc = new Scanner(System.in);
    int a,b;
    System.out.println("Enter value of a:");
    a = sc.nextInt();
    System.out.println("Enter value of b:");
    b = sc.nextInt();
    System.out.println("Subtraction = " + (a-b));
}
    public double division() 
    {
        Scanner sc = new Scanner(System.in);
        int a, b;

        System.out.println("Enter value of a:");
        a = sc. nextInt();
        System.out.println("Enter value of b");
        b = sc.nextInt();
        if(b != 0)
        {
            return (double) a / b;

        }
        else

            {
                System.out.println("Division by zero not allowed");
                return 0;
            }
    }
    
}
public class Demo {
    public static void main(String[] args)
    {
        System.out.println("Hello world");

        Calc obj = new Calc();
        obj.subtract();

        double result = obj.division();
        System.out.println("Division = " + result);
        System.out.println("Bye Bye");
    }
}

