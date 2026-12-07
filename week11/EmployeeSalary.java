import java.io.*;
import java.util.*;

class EmployeeSalary
{
    static void storeEmployees(int n) throws IOException
    {
        Scanner sc = new Scanner(System.in);
        FileWriter fw = new FileWriter("employee.txt");
        BufferedWriter bw = new BufferedWriter(fw);

        for(int i = 0; i < n; i++)
        {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Basic Salary: ");
            double basic = sc.nextDouble();

            bw.write(id + "," + name + "," + basic);
            bw.newLine();
        }

        bw.close();
    }

    static void processEmployees() throws IOException
    {
        FileReader fr = new FileReader("employee.txt");
        BufferedReader br = new BufferedReader(fr);

        FileWriter fw = new FileWriter("processed.txt");
        BufferedWriter bw = new BufferedWriter(fw);

        String line;
        double maxGross = 0;
        String highestEmployee = "";

        while((line = br.readLine()) != null)
        {
            String data[] = line.split(",");

            int id = Integer.parseInt(data[0]);
            String name = data[1];
            double basic = Double.parseDouble(data[2]);

            double hra = basic * 0.20;
            double da = basic * 0.10;
            double gross = basic + hra + da;

            bw.write(id + " " + name + " " + basic + " " + hra + " " + da + " " + gross);
            bw.newLine();

            if(gross > maxGross)
            {
                maxGross = gross;
                highestEmployee = name;
            }
        }

        br.close();
        bw.close();

        System.out.println("Employee with highest gross salary: " + highestEmployee);
        System.out.println("Highest Gross Salary: " + maxGross);
    }

    public static void main(String[] args) throws IOException
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        storeEmployees(n);
        processEmployees();
    }
}