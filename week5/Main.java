import java.util.Scanner;

class Employee{
    int id;
    String name;
    double salary;

    Employee(){
        id=0;
        name="Unknown";
        salary=0;
    }

    Employee(int id,String name){
        this.id=id;
        this.name=name;
    }

    double calculateSalary(){
        return salary;
    }

    double calculateSalary(int hours){
        return salary;
    }

    void display(){
        System.out.println("Employee ID: "+id);
        System.out.println("Employee Name: "+name);
    }
}

class Payroll extends Employee{
    Payroll(){
        super();
    }

    Payroll(int id,String name){
        super(id,name);
    }

    double calculateSalary(){
        return salary;
    }

    double calculateSalary(int hours){
        return salary;
    }
}

class FullTimeEmployee extends Payroll{
    int hours;

    FullTimeEmployee(int id,String name,int hours){
        super(id,name);
        this.hours=hours;
    }

    double calculateSalary(){
        if(hours<=8)
            salary=30000;
        else if(hours<=10)
            salary=35000;
        else
            salary=40000;

        if(hours>8)
            salary+=(hours-8)*500;

        return salary;
    }

    double calculateSalary(int hours){
        this.hours=hours;
        return calculateSalary();
    }
}

class ContractEmployee extends Payroll{
    int hours;
    double hourlyRate;

    ContractEmployee(int id,String name,int hours,double hourlyRate){
        super(id,name);
        this.hours=hours;
        this.hourlyRate=hourlyRate;
    }

    double calculateSalary(){
        salary=hours*hourlyRate;

        if(hours>6)
            salary+=(hours-6)*200;

        return salary;
    }

    double calculateSalary(int hours){
        this.hours=hours;
        return calculateSalary();
    }
}

public class Main{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);

        System.out.print("Enter employee ID: ");
        int id=s.nextInt();

        System.out.print("Enter employee name: ");
        String name=s.next();

        System.out.print("Enter employee type (1-Full Time, 2-Contract): ");
        int type=s.nextInt();

        System.out.print("Enter number of hours worked: ");
        int hours=s.nextInt();

        Employee emp;

        if(type==1){
            emp=new FullTimeEmployee(id,name,hours);
        }
        else if(type==2){
            System.out.print("Enter hourly rate: ");
            double rate=s.nextDouble();
            emp=new ContractEmployee(id,name,hours,rate);
        }
        else{
            System.out.println("Invalid employee type");
            return;
        }

        double total=emp.calculateSalary();

        System.out.println();
        emp.display();
        System.out.println("Hours Worked: "+hours);
        System.out.println("Total Salary: "+total);

        System.out.println();
        System.out.println("Compile Time Polymorphism Demonstration:");
        System.out.println("Salary: "+emp.calculateSalary(hours));
    }
}