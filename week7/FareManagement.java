import java.util.Scanner;

interface FarePolicy{
    double SERVICE_CHARGE=20.0;

    double calculateFare(double distance,double baseRate);

    static void displayPolicy(){
        System.out.println("Fare policy includes distance, surcharge, discount and service charge.");
    }

    default void displayServiceCharge(){
        System.out.println("Service charge: "+SERVICE_CHARGE);
    }

    default double addServiceCharge(double fare){
        return fare+SERVICE_CHARGE;
    }

    private double applySurcharge(double fare,double surcharge){
        return fare+(fare*surcharge/100);
    }

    default double calculateSurcharge(double fare,double surcharge){
        return applySurcharge(fare,surcharge);
    }
}

interface DiscountPolicy extends FarePolicy{
    double DISCOUNT_LIMIT=500.0;

    double calculateDiscount(double fare);

    default void displayDiscount(){
        System.out.println("Discount policy is applicable based on the final fare.");
    }
}

class StandardFare implements FarePolicy,DiscountPolicy{
    public double calculateFare(double distance,double baseRate){
        double fare=distance*baseRate;
        fare=calculateSurcharge(fare,5);
        fare=addServiceCharge(fare);
        return fare;
    }

    public double calculateDiscount(double fare){
        if(fare>=DISCOUNT_LIMIT)
            return fare*0.05;
        return 0;
    }
}

class PeakFare implements FarePolicy,DiscountPolicy{
    public double calculateFare(double distance,double baseRate){
        double fare=distance*baseRate;
        fare=calculateSurcharge(fare,20);
        fare=addServiceCharge(fare);
        return fare;
    }

    public double calculateDiscount(double fare){
        if(fare>=DISCOUNT_LIMIT)
            return fare*0.10;
        return 0;
    }
}

public class FareManagement{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);

        System.out.print("Enter distance travelled (km): ");
        double distance=s.nextDouble();

        System.out.print("Enter base rate per km: ");
        double baseRate=s.nextDouble();

        System.out.print("Enter journey type (1-Standard, 2-Peak): ");
        int type=s.nextInt();

        FarePolicy policy;

        if(type==1)
            policy=new StandardFare();
        else if(type==2)
            policy=new PeakFare();
        else{
            System.out.println("Invalid journey type.");
            return;
        }

        double fare=policy.calculateFare(distance,baseRate);
        DiscountPolicy discountPolicy=(DiscountPolicy)policy;
        double discount=discountPolicy.calculateDiscount(fare);
        double finalFare=fare-discount;

        System.out.println();
        System.out.println("Fare Details:");
        System.out.println("Distance: "+distance+" km");
        System.out.println("Base Rate: "+baseRate);
        System.out.println("Fare before discount: "+fare);
        System.out.println("Discount: "+discount);
        System.out.println("Final Fare: "+finalFare);

        System.out.println();
        policy.displayServiceCharge();
        discountPolicy.displayDiscount();
        FarePolicy.displayPolicy();

        s.close();
    }
}