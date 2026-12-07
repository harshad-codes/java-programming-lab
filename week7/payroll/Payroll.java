package payroll;

import employee.Employee;

public class Payroll
{
    public double calculateSalary(Employee e,double basic)
    {
        double hra=basic*0.20;
        double da=basic*0.10;
        return basic+hra+da;
    }

    public void displaySalary(Employee e,double salary)
    {
        System.out.println("Employee: "+e.name);
        System.out.println("Salary: "+salary);
    }
}