package inheritanceassignment;

import java.util.Scanner;

public class Employee 
{
	double basicPay, deduction, bonus;

   public void getDetails()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Basic Pay: ");
        basicPay = sc.nextDouble();
        System.out.print("Enter Deduction: ");
        deduction = sc.nextDouble();
        System.out.print("Enter Bonus: ");
        bonus = sc.nextDouble();
    }	

}
