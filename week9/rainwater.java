import java.util.*;

class InvalidHeightException extends Exception
{
    InvalidHeightException(String message)
    {
        super(message);
    }

    public String toString()
    {
        return "Invalid height";
    }
}

public class rainwater
{
    static void getInput(Scanner s,int n,int a[]) throws InvalidHeightException
    {
        for(int i=0;i<n;i++)
        {
            try
            {
                a[i]=s.nextInt();

                if(a[i]<0)
                {
                    throw new InvalidHeightException("Negative building height is not allowed");
                }
            }
            catch(InputMismatchException e)
            {
                System.out.println("Invalid input type");
                s.next();
                i--;
            }
        }
    }

    static int findMin(int a,int b)
    {
        if(a<=b)
        {
            return a;
        }
        return b;
    }

    static int maxwater(int a[],int n)
    {
        int sum=0;

        for(int i=1;i<n-1;i++)
        {
            int left=a[0];
            int right=a[n-1];

            for(int j=0;j<i;j++)
            {
                if(a[j]>left)
                {
                    left=a[j];
                }
            }

            for(int j=i+1;j<n;j++)
            {
                if(a[j]>right)
                {
                    right=a[j];
                }
            }

            int unit=findMin(left,right);

            if(unit>a[i])
            {
                sum+=unit-a[i];
            }
        }

        return sum;
    }

    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);

        try
        {
            System.out.print("Enter the number of buildings: ");
            int size=s.nextInt();

            if(size<=0 || size>100)
            {
                throw new ArrayIndexOutOfBoundsException();
            }

            int a[]=new int[100];

            getInput(s,size,a);

            System.out.println("Amount of water trapped: "+maxwater(a,size));
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Array index out of bound");
        }
        catch(InvalidHeightException e)
        {
            System.out.println(e);
            System.out.println(e.getMessage());
        }
        catch(InputMismatchException e)
        {
            System.out.println("Invalid input type");
        }

        s.close();
    }
}