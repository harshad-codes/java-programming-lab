import java.util.Scanner;
public class arithmetic {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a byte value: ");
		byte b = sc.nextByte();
		System.out.print("Enter a short value: ");
		short s = sc.nextShort();
		System.out.print("Enter an int value: ");
		int i = sc.nextInt();
		System.out.print("Enter a float value: ");
		float f = sc.nextFloat();
		System.out.print("Enter a double value: ");
		double d = sc.nextDouble();
		int result1 = b + s;
		System.out.println("byte + short = " + result1);
		System.out.println("Result Data Type: int");
		int result2 = s + i;
		System.out.println("short + int = " + result2);
		System.out.println("Result Data Type: int");
		float result3 = i + f;
		System.out.println("int + float = " + result3);
		System.out.println("Result Data Type: float");
		double result4 = f + d;
		System.out.println("float + double = " + result4);
		System.out.println("Result Data Type: double");
		double result5 = b + s + i + f + d;
		System.out.println("byte + short + int + float + double = " + result5);
		System.out.println("Result Data Type: double");
	}
}