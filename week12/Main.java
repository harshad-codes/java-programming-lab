import java.util.*;

class EmployeeManagement {
    int noc;
    double rating;
    double score;
    static double result;   
    EmployeeManagement(int noc, double rating, double score) {
        this.noc = noc;
        this.rating = rating;
        this.score = score;
    }

    void display() {                       
        System.out.println("Employee Details");
    }

    
    class Inner1 {
        void calculate() {
            int certPoints = noc * 25;
            if (certPoints > 100) {      
                certPoints = 100;
            }
            result = certPoints + rating * 10 + score;
            class Inner3 {
                void show() {
                    if (result <= 100)
                        System.out.println("Category: Need improvement");
                    else if (result <= 200)
                        System.out.println("Category: Good");
                    else
                        System.out.println("Category: Best");
                }
            }
            new Inner3().show();
        }
    }

    
    static class Inner2 {
        void display() {
            System.out.println("Appraisal score of the employee [Out of 300]: " + result);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter the number of certificates: ");
        int noc = s.nextInt();
        System.out.print("Enter the ratings [1-10]: ");
        double rating = s.nextDouble();
        System.out.print("Enter mandatory test score [0-100]: ");
        double score = s.nextDouble();
        s.close();
        
        EmployeeManagement emp = new EmployeeManagement(noc, rating, score) {
            
            void display() {
                System.out.println("Employee Details:");
                System.out.println("Number of certificates: " + this.noc);
                System.out.println("Ratings: " + this.rating);
                System.out.println("Test score: " + this.score);
            }
        };
        emp.display();

        EmployeeManagement.Inner1 in1 = emp.new Inner1();
        in1.calculate();

        EmployeeManagement.Inner2 in2 = new EmployeeManagement.Inner2();
        in2.display();
    }
}