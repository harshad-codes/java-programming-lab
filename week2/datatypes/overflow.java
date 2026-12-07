public class overflow{
	public static void main(String[] args){
		int max=Integer.MAX_VALUE;
		System.out.println("Maximum value of int: "+ max);
		max=max+1;
		System.out.println("After adding 1 to max: "+ max +"(Integer overflow)");
	}
}