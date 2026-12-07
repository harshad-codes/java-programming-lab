import java.util.Scanner;

class Customer{
    int id,nodays;
    String category;
    int price;

    Customer(){
        id=1;
        nodays=5;
        category="Silver";
        price=1000;
    }

    Customer(int id,int nodays,String category,int price){
        this.id=id;
        this.nodays=nodays;
        this.category=category;
        this.price=price;
    }

    void getDetails(Scanner s){
        System.out.print("Enter customer ID: ");
        id=s.nextInt();
        System.out.print("Enter number of days: ");
        nodays=s.nextInt();
        System.out.print("Enter category: ");
        category=s.next();
        System.out.print("Enter the actual price of mobile: ");
        price=s.nextInt();
    }

    void dispDetails(int fine){
        if(fine==-1){
            System.out.println("Invalid no of days");
            return;
        }
        if(fine==-2){
            System.out.println("Invalid category");
            return;
        }
        System.out.println("Customer details:");
        System.out.println("Customer ID: " + id);
        System.out.println("Category: " + category);
        System.out.println("Delayed days: " + nodays);
        System.out.println("Actual bill amount: " + price);
        System.out.println("Penalty fee amount: " + fine);
        System.out.println("Total amount to pay: " + (price + fine));
    }

    int calcSilver(int n){
        int fine=0;
        if(n<=5){
            return fine;
        }
        if(n>=6){
            int i1=5;
            while(i1!=11 && i1!=n){
                fine+=5;
                i1++;
            }
            if(n>=11){
                int i2=10;
                while(i2!=21 && i2!=n){
                    fine+=10;
                    i2++;
                }
                if(n>=21){
                    int i3=20;
                    while(i3!=n){
                        fine+=15;
                        i3++;
                    }
                }
            }
        }
        return fine;
    }

    int calcGold(int n){
        int fine=0;
        if(n<=7){
            return fine;
        }
        if(n>=8){
            int i1=7;
            while(i1!=15 && i1!=n){
                fine+=4;
                i1++;
            }
            if(n>=16){
                int i2=15;
                while(i2!=25 && i2!=n){
                    fine+=8;
                    i2++;
                }
                if(n>25){
                    int i3=25;
                    while(i3!=n){
                        fine+=12;
                        i3++;
                    }
                }
            }
        }
        return fine;
    }

    int calcPlatinum(int n){
        int fine=0;
        if(n<=11){
            return fine;
        }
        if(n>=12){
            int i1=11;
            while(i1!=20 && i1!=n){
                fine+=3;
                i1++;
            }
            if(n>=21){
                int i2=20;
                while(i2!=30 && i2!=n){
                    fine+=6;
                    i2++;
                }
                if(n>30){
                    int i3=30;
                    while(i3!=n){
                        fine+=10;
                        i3++;
                    }
                }
            }
        }
        return fine;
    }

    int findCalc(){
        int result=0;
        if(nodays<0){
            return -1;
        }
        if(category.equalsIgnoreCase("Silver")){
            result=calcSilver(nodays);
        }
        else if(category.equalsIgnoreCase("Gold")){
            result=calcGold(nodays);
        }
        else if(category.equalsIgnoreCase("Platinum")){
            result=calcPlatinum(nodays);
        }
        else{
            return -2;
        }
        return result;
    }
}

public class penalty{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the number of customers: ");
        int n=s.nextInt();
        Customer cus[]=new Customer[n];
        System.out.println();
        for(int i=0;i<n;i++){
            cus[i]=new Customer();
            cus[i].getDetails(s);
            System.out.println();
            int fine=cus[i].findCalc();
            cus[i].dispDetails(fine);
            System.out.println();
        }
        Customer c=new Customer(101,10,"Gold",1500);
        int fine=c.findCalc();
        System.out.println("Parameterized constructor demonstration:");
        c.dispDetails(fine);
        System.out.println();
    }
}