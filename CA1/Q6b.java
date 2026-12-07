import java.util.*;
class OnlineShoppingApp{
    int customer[][]=new int[100][];
    int total;
    void getInput(int n,Scanner s)
    {
        for(int i=0;i<n;i++)
        {
            System.out.print("Enter the number of products for customer "+(i+1)+": ");
            int size=s.nextInt();
            customer[i]=new int[size]; 
            System.out.println("Enter the PRODUCT IDS: ");
            for(int j=0;j<size;j++){
                customer[i][j]=s.nextInt();
            }
        }
    }
    void ascending(int n)
    {
        for(int i=0;i<n;i++)
        {
            Arrays.sort(customer[i]);
        }
    }
    void display(int n)
    {
        total=0;
        for(int i=0;i<n;i++)
        {
            System.out.print("Customer number "+(i+1)+",  Product IDs:");
            for(int j=0;j<customer[i].length;j++)
            {
                System.out.print(customer[i][j]+" ");
            }
            System.out.print(",  Total number of products: "+customer[i].length);
            total+=customer[i].length;
            System.out.println();
        }
        System.out.println();
        System.out.println("Total number of products purchased by all customers: "+total);
    }
}
public class Q6b{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        OnlineShoppingApp obj=new OnlineShoppingApp();
        System.out.print("Enter the number of customers: ");
        int size=sc.nextInt();
        obj.getInput(size,sc);
        System.out.println();
        obj.ascending(size);
        obj.display(size);
    }
}