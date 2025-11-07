package superassignment;
import java.util.Scanner;

public class CheckDivisible extends Addition
{
	public void check(int a, int b) 
    {
	        int sum = super.add(a, b);
	        System.out.println("Addition Result: " + sum);

	        if (sum % 10 == 0)
	        {
	            System.out.println("The result is divisible by 10.");
	        } 
	        else 
	        {
	            System.out.println("The result is NOT divisible by 10.");
	        }
	    }

	public static void main(String[] args)
	{

	Scanner sc = new Scanner(System.in);
	
    System.out.print("Enter first number: ");
    int num1 = sc.nextInt();

    System.out.print("Enter second number: ");
    int num2 = sc.nextInt();

    CheckDivisible obj = new CheckDivisible();
    obj.check(num1, num2);
}

}
