package inheritanceassignment;

public class TotalSalary extends SalaryDetails
{

	double totalSalary;

    void calculateTotal()
    {
        totalSalary = basicPay + hra - pf - deduction + bonus;
    }
}

