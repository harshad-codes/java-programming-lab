import java.util.Scanner;
public class shop{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the number of products: ");
        int np=s.nextInt();
        String a[][]=new String[50][50];
        String category[]={"Electronics","Groceries","Stationery"};
        for(int i=0;i<3;i++){
            System.out.println("Enter the product details for catgeory "+(i+1)+":");
            for(int j=0;j<np;j++){
                System.out.print("Enter Product "+(j+1)+" Quantity:");
                a[i][j]=s.next();
            }
            System.out.println();
        }
        System.out.println();
        String b[][]=new String[50][50];
        int x=-1;
        for(int i=0;i<(3*np);i++){
            if(i%np==0){
                System.out.println();
                x++;
                System.out.println("For "+category[x]);
            }
            for(int j=0;j<3;j++){
                if(j==0){
                    System.out.print("Enter product name:");
                    b[i][j]=s.next();
                }
                else if(j==2){
                    System.out.print("Enter price: ");
                    b[i][j]=s.next();
                }
                else{
                    b[i][j]=category[x];
                }
            }
        }
        System.out.println();
        System.out.println("Quantity sold:");
        System.out.print("Category\t");
        for(int i=0;i<np;i++){
            System.out.print("Product"+(i+1)+" ");
        }
        System.out.println();
        for(int i=0;i<3;i++){
            System.out.print(category[i]);
            System.out.print("\t");
            for(int j=0;j<np;j++){
                System.out.print("  "+a[i][j]+"  "+"\t");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("Product details:");
        System.out.println("Product"+"\t\t"+"Category"+"\t"+"Price");
        for(int i=0;i<(3*np);i++){
            for(int j=0;j<3;j++){
                System.out.print(b[i][j]+"\t\t");
            }
            System.out.println();
        }
        int c[][]=new int[50][50];
        int d[][]=new int[50][50];
        for(int i=0;i<3;i++){
            for(int j=0;j<np;j++){
                c[i][j]=Integer.parseInt(a[i][j]);
            }
        }
        for(int i=0;i<(3*np);i++){
            d[i][2]=Integer.parseInt(b[i][2]);
        }
        int sales[]=new int[50];
        int index=0;

        for(int i=0;i<3;i++){
            for(int j=0;j<np;j++){
                sales[index]=c[i][j]*d[index][2];
                index++;
            }
        }
        System.out.println("Total sales amount of each product");
        System.out.println("Product"+"\t\t"+"Sales amount");
        for(int i=0;i<(3*np);i++){
            System.out.println(b[i][0]+"\t\t"+sales[i]);
        }
        int totQ[]=new int[50];
        int totS[]=new int[50];
        for(int i=0;i<3;i++){
            totQ[i]=0;
            for(int j=0;j<np;j++){
                totQ[i]+=c[i][j];
            }
        }
        int y=0;
        for(int i=0;i<3;i++){
            totS[i]=0;
            for(int j=0;j<np;j++){
                totS[i]+=sales[y];
                y++;
            }
        }
        int grandTot=0;
        for(int i=0;i<3;i++){
            grandTot+=totS[i];
        }
        System.out.println("Category wise report:");
        System.out.println("Category name"+"\t"+"Total quantity sold"+"\t"+"Total sales amount");
        for(int i=0;i<3;i++){
            System.out.println(category[i]+"\t"+totQ[i]+"\t\t\t"+totS[i]);
        }
        System.out.println();
        System.out.println("Grand total sale of all categories: "+grandTot);
    }
}