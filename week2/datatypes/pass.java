import java.util.Scanner;
public class pass{
	public static void main(String[] args){
		int marks;
		Scanner s=new Scanner(System.in);
		System.out.print("Enter marks: ");
		marks=s.nextInt();
		boolean b1;
		if(marks>=50){
			b1=true;
		}
		else{
			b1=false;
		}
		if(b1){
			System.out.println("Pass");
		}
		else{
			System.out.println("Fail");
		}
	}
}