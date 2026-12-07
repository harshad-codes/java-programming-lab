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

public class maxwater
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
                    throw new InvalidHeightException("Negative height is not allowed");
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
        int max=0;

        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                int water=findMin(a[i],a[j])*(j-i);

                if(water>max)
                {
                    max=water;
                }
            }
        }

        return max;
    }

    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);

        try
        {
            System.out.print("Enter the size of array: ");
            int size=s.nextInt();

            if(size<=0 || size>100)
            {
                throw new ArrayIndexOutOfBoundsException();
            }

            int a[]=new int[100];

            getInput(s,size,a);

            System.out.println("Maximum amount of water: "+maxwater(a,size));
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