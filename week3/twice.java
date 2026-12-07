import java.util.Scanner;
public class twice{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Enter size of the array: ");
        int size=s.nextInt();
        int a[]=new int[100];
        System.out.println("Enter the elements of array: ");
        for(int i=0;i<size;i++){
            a[i]=s.nextInt();
        }
        int num=0;
        for(int i=0;i<size;i++){
            int count=0;
            for(int j=0;j<size;j++){
                if(a[i]==a[j]){
                    count++;
                }
            }
            if(count==2){
                num=a[i];
            }    
        }
        if(num!=0){
            System.out.println(num+" is entered two times");
        }
        else{
            System.out.println("No element is entered twice");
        }
    }
}