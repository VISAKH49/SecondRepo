package polymorphismassignment;

import java.util.Scanner;
public class OffSeason extends OnSeason 
{
	public void discount(double price) 
	{
        double discount = 0.15 * price;
        double finalPrice = price - discount;
        System.out.println("Offseason Purchase");
        System.out.println("Original Price : " + price);
        System.out.println("Discount (15%) : " + discount);
        System.out.println("Final Price    : " + finalPrice);
    }

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter the purchase amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter season (on/off): ");
        String season = sc.next();
        
        OnSeason obj;
        
        if (season.equalsIgnoreCase("on")) {
            obj = new OnSeason();  
        } 
        else
        {
            obj = new OffSeason();
        }
        obj.discount(amount);
    

	}

}
