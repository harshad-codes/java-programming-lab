public class conversion{
	public static void main(String[] args){
		byte b1=127;
		int i1=b1;
		System.out.println("Byte to int: " + i1 + "(Implicit)");
		int i2=1200;
		float f1=i2;
		System.out.println("int to float: "+ f1 + "(Implicit)");
		float f2=3.145f;
		double d1=f2;
		System.out.println("float to double: "+ d1 + "(Implicit)");
		double d2=6.67676767;
		int i3=(int)d2;
		System.out.println("double to int: "+ i3 + "(Explicit)");
		int i4=65;
		char c1=(char)i4;
		System.out.println("int to char: "+ c1 + "(Explicit)");
	}
}