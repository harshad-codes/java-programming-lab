import java.util.*;
import java.time.*;

public class EmployeeAttendance{
    static String getName(Scanner sc){
        System.out.print("Enter employee name: ");
        String name=sc.nextLine();
        return name.trim().toUpperCase();
    }

    static int getId(Scanner sc){
        System.out.print("Enter employee ID: ");
        return Integer.parseInt(sc.nextLine());
    }

    static LocalTime getLoginTime(Scanner sc){
        System.out.print("Enter login time (HH:MM:SS): ");
        return LocalTime.parse(sc.nextLine());
    }

    static LocalTime getLogoutTime(Scanner sc){
        System.out.print("Enter logout time (HH:MM:SS): ");
        return LocalTime.parse(sc.nextLine());
    }

    static Duration calculateDuration(LocalTime login,LocalTime logout){
        return Duration.between(login,logout);
    }

    static void checkAttendance(Duration duration){
        long hours=duration.toHours();
        System.out.println("Total Working Hours: "+hours);
        if(hours>=8){
            System.out.println("Attendance Approved");
        }
        else{
            System.out.println("Insufficient Working Hours");
        }
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String name=getName(sc);
        int id=getId(sc);
        LocalTime login=getLoginTime(sc);
        LocalTime logout=getLogoutTime(sc);

        System.out.println("\nEmployee Name: "+name);
        System.out.println("Employee ID: "+id);
        System.out.println("Login Time: "+login);
        System.out.println("Logout Time: "+logout);

        Duration duration=calculateDuration(login,logout);

        checkAttendance(duration);

        sc.close();
    }
}