package encapsulationassignment;
import java.util.Scanner;

public class ATM {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

       
        Bank bank = new Bank(5000.00);

        
        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        
        User user = new User(enteredPin);

       
        bank.setPin(user);

        
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

       
        bank.withdraw(amount);

        sc.close();

	}

}
