import java.util.Scanner;
class pos_int{
	public static void main(String[] args){
		int num,digit1,digit2;
		Scanner S=new Scanner(System.in);
		System.out.println("Enter a positive integer: ");
		num=S.nextInt();
		int sum=0,temp=num;
		while(num!=0){
			sum=sum+(num%10);
			num/=10;
		}
		System.out.println("Sum of the digits: "+ sum);
		System.out.println("Enter a digit to find it's availabilty: ");
		digit1=S.nextInt();
		num=temp;
		int flag=0;
		while(num!=0){
			if(num%10==digit1){
				flag=1;
				break;
			}
			num/=10;
		}
		if(flag==1){
			System.out.println("Present");
		}
		else{
			System.out.println("Absent");
		}
		System.out.println("Enter a digit to find it's value: ");
		digit2=S.nextInt();
		num=temp;
		int i=1;
		int face_val=0,place_val=0;
		while(num!=0){
			if(num%10==digit2){
				face_val=digit2;
				place_val=face_val*i;
				break;
			}
			i=i*10;
			num/=10;
		}
		if(num==0){
			System.out.println("Digit not present");
		}
		else{
			System.out.println("Face value = " + face_val);
			System.out.println("Place value = " + place_val);
		}	
	}
}