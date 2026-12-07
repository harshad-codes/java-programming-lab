import java.util.Scanner;

abstract class Booking{
    final static double tax=0.12;
    static int totalbook;
    static int totalbook1,totalbook2,totalbook3;
    static int ids[]=new int[100];
    static int idcount;

    static{
        totalbook=0;
        totalbook1=0;
        totalbook2=0;
        totalbook3=0;
        idcount=0;
    }

    final int id;
    double total;

    Booking(int id){
        this.id=id;
    }

    abstract void calculate(int days);

    static boolean checkID(int id){
        for(int i=0;i<idcount;i++){
            if(ids[i]==id)
                return false;
        }
        ids[idcount++]=id;
        return true;
    }

    void disp(int days){
        System.out.println("Booking ID: "+id);
        System.out.println("Number of days: "+days);
        System.out.println("Total bill amount: "+total);
    }

    static void display(){
        System.out.println("Total number of bookings: "+totalbook);
    }
}

class Standard extends Booking{
    Standard(int id){
        super(id);
    }

    void calculate(int days){
        double roomCharge=days*700;
        total=roomCharge+(roomCharge*tax);
        totalbook++;
        totalbook1++;
    }
}

class Deluxe extends Booking{
    Deluxe(int id){
        super(id);
    }

    void calculate(int days){
        double roomCharge=days*1200;
        total=roomCharge+(roomCharge*tax);
        totalbook++;
        totalbook2++;
    }
}

class Suite extends Booking{
    Suite(int id){
        super(id);
    }

    void calculate(int days){
        double roomCharge=days*1800;
        total=roomCharge+(roomCharge*tax);
        totalbook++;
        totalbook3++;
    }
}

public class HotelRoom{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);

        System.out.print("Enter the number of bookings: ");
        int size=s.nextInt();

        for(int i=0;i<size;i++){
            System.out.print("Enter category(Standard(1)/Deluxe(2)/Suite(3)): ");
            int category=s.nextInt();

            System.out.print("Enter ID: ");
            int id=s.nextInt();

            if(!Booking.checkID(id)){
                System.out.println("ID already exists. Enter a unique ID.");
                i--;
                continue;
            }

            System.out.print("Enter the number of days: ");
            int days=s.nextInt();

            Booking b;

            switch(category){
                case 1:
                    b=new Standard(id);
                    break;
                case 2:
                    b=new Deluxe(id);
                    break;
                case 3:
                    b=new Suite(id);
                    break;
                default:
                    System.out.println("Invalid category.");
                    i--;
                    continue;
            }

            b.calculate(days);

            System.out.println();
            System.out.println("Booking Details:");
            b.disp(days);
            System.out.println();
        }

        Booking.display();
        s.close();
    }
}