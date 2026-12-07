public class invFull{
    public static void main(String[] args){
        int n=5,i=n;
        while(i>=1){
            int j=1;
            while(j<=n-i){
                System.out.print(" ");
                j++;
            }
            int k=1;
            while(k<=2*i-1){
                System.out.print("*");
                k++;
            }
            System.out.println();
            i--;
        }
    }
}