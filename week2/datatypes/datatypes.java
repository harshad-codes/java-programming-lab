import java.util.Scanner;
public class dataTypes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age of student: ");
        byte age = sc.nextByte();
        System.out.print("Enter population of city: ");
        int population = sc.nextInt();
        System.out.print("Enter mobile number: ");
        long mobileNumber = sc.nextLong();
        System.out.print("Enter temperature in Celsius: ");
        float temperature = sc.nextFloat();
        System.out.print("Enter grade: ");
        char grade = sc.next().charAt(0);
        System.out.print("Enter pass/fail status (true/false): ");
        boolean passStatus = sc.nextBoolean();
        System.out.print("Enter distance between two cities (km): ");
        double distance = sc.nextDouble();
        System.out.print("Enter percentage of marks: ");
        float percentage = sc.nextFloat();
        System.out.println("\nStored Values:");
        System.out.println("Age               : " + age);
        System.out.println("Population        : " + population);
        System.out.println("Mobile Number     : " + mobileNumber);
        System.out.println("Temperature       : " + temperature);
        System.out.println("Grade             : " + grade);
        System.out.println("Pass/Fail Status  : " + passStatus);
        System.out.println("Distance          : " + distance);
        System.out.println("Percentage        : " + percentage);
	}
}