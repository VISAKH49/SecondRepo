package inheritanceassignment;

public class SalarySlip extends TotalSalary 
{
	void displaySlip() {
        System.out.println("SALARY SLIP");
        System.out.println("Basic Pay : " + basicPay);
        System.out.println("Deduction : " + deduction);
        System.out.println("HRA (5%)  : " + hra);
        System.out.println("PF (20%)  : " + pf);
        System.out.println("Bonus     : " + bonus);
        System.out.println("Total Salary by Hand : " + totalSalary);
       
    }

	public static void main(String[] args) {
		 SalarySlip emp = new SalarySlip();   

	        emp.getDetails();          
	        emp.calculateAllowances();
	        emp.calculateTotal();      
	        emp.displaySlip();         
	    }

	}


