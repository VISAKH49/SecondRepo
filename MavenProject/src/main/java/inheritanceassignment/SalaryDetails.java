package inheritanceassignment;

public class SalaryDetails extends Employee
{
	double hra, pf;

   public void calculateAllowances()
    {
        hra = 0.05 * basicPay;   
        pf = 0.20 * basicPay;   
    }

}
