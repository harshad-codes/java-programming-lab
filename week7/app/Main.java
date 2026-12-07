package app;

import employee.Employee;
import payroll.Payroll;
import report.Report;

public class Main
{
    public static void main(String args[])
    {
        Employee e=new Employee(101,"Harshad","CSE");
        Payroll p=new Payroll();
        Report r=new Report();

        r.generate(e,p,30000);
    }
}