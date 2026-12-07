import java.util.Formatter;
public class precision{
	public static void main(String[] args){
		float f=0.1f;
		double d=0.1;
		System.out.printf("Value of float:%.30f ", f);
		System.out.println();
		System.out.printf("Value of double:%.30f ", d);
		System.out.println();
	}
}