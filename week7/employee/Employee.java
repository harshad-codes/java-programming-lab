package employee;

public class Employee
{
    public int id;
    public String name;
    public String department;

    public Employee(int id,String name,String department)
    {
        this.id=id;
        this.name=name;
        this.department=department;
    }

    public void display()
    {
        System.out.println("Employee ID: "+id);
        System.out.println("Employee Name: "+name);
        System.out.println("Department: "+department);
    }
}