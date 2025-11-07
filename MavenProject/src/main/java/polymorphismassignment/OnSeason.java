package polymorphismassignment;
import java.util.Scanner;
public class OnSeason
{
	
	   public double price;

	   public void discount(double price)
	   {
	        double discount = 0.40 * price;
	        double finalPrice = price - discount;
	        System.out.println("Onseason Purchase");
	        System.out.println("Original Price : " + price);
	        System.out.println("Discount (40%) : " + discount);
	        System.out.println("Final Price    : " + finalPrice);
	    }
}
	


