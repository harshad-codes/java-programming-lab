package report;

import employee.Employee;
import payroll.Payroll;

public class Report
{
    public void generate(Employee e,Payroll p,double basic)
    {
        double salary=p.calculateSalary(e,basic);

        System.out.println("\nEmployee Report");
        e.display();
        p.displaySalary(e,salary);
    }
}