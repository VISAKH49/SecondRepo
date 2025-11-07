package encapsulationassignment;

public class Bank {
	
	    private int pin;
	    private double balance;

	    public Bank(double initialBalance) {
	        this.balance = initialBalance;
	    }

	    
	    public void setPin(User user) {
	        this.pin = user.getPin();
	    }

	    
	    public boolean validatePin() {
	        int[] validPins = {1001, 1234, 1212};
	        for (int vp : validPins) {
	            if (this.pin == vp) {
	                return true;
	            }
	        }
	        return false;
	    }

	    
	    public void withdraw(double amount) {
	        if (!validatePin()) {
	            System.out.println("Invalid PIN. Transaction cancelled.");
	            return;
	        }

	        if (amount <= 0) {
	            System.out.println("Enter a positive amount to withdraw.");
	            return;
	        }

	        if (amount > balance) {
	            System.out.println("Insufficient funds. Current balance: " + balance);
	            return;
	        }

	        balance -= amount;
	        System.out.printf("Please collect your cash: %.2f%n", amount);
	        System.out.printf("Remaining balance: %.2f%n", balance);
	    }


	    public void deposit(double amount) {
	        if (amount > 0) balance += amount;
	    }

	  
	    public double getBalance() {
	        return balance;
	    }
}
