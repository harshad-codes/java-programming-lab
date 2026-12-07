import java.util.Scanner;
public class unicode {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter a character: ");
		char ch = s.next().charAt(0);
		int unicode = ch;
		System.out.println("Unicode value: " + unicode);
		unicode = unicode + 5;
		char result=(char) unicode;
		System.out.println("After adding 5: " + result);
	}
}
	