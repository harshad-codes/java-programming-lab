import java.util.*;
abstract class Hospital
{
    int id;
    static double treatmentCharge;
    final double tax=0.12;
    static double total;
    void getInput(Scanner s)
    {
        System.out.print("Enter Patient ID: ");
        id=s.nextInt();
        System.out.print("Enter treatment charge: ");
        treatmentCharge=s.nextDouble();
    }
    abstract void calculate();
    void display()
    {
        System.out.println("Patient ID: "+id);
    }
    void display(String type)
    {
        System.out.println(type+" details: ");
        display();
    } 
    static void disp()
    {
        System.out.println("Total bill: "+total);
    }
}
class Inpatient extends Hospital{
    double roomCharge;
    Inpatient(double roomCharge)
    {
        this.roomCharge=roomCharge;
    }
    void calculate()
    {
        total=(treatmentCharge+roomCharge)+(treatmentCharge+roomCharge)*tax;
    }
   void display()
    {
        System.out.println("Inpatient details: ");
        super.display();
    }
}
class Outpatient extends Hospital{
    double consultFee;
    Outpatient(double consultFee)
    {
        this.consultFee=consultFee;
    }
    void calculate()
    {
        total=(treatmentCharge+consultFee)+(treatmentCharge+consultFee)*tax;
    }
    void display()
    {
        System.out.println("Outpatient details: ");
        super.display();
    }
}
public class Q10{
    public static void main(String[] args)
    {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter a choice (1-Inpatient/2-Outpatient): ");
        int c=s.nextInt();
        double rc;
        if(c==1)
        {
            System.out.print("Enter room charge: ");
            rc=s.nextDouble();
            Hospital h=new Inpatient(rc);
            h.getInput(s);
            h.calculate();
            h.display();
        }
        else if(c==2)
        {
            System.out.print("Enter consultation fee: ");
            rc=s.nextDouble();
            Hospital h=new Outpatient(rc);
            h.getInput(s);
            h.calculate();
            h.display();
        }
        Hospital.disp();
    }
}