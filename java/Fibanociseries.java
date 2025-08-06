
import java.util.Scanner;

public class Fibanociseries{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int f1=0;int f2=1;int f0;
        System.out.println(f1);
        System.out.println(f2  + f1);
        for(int i=0;i<n-2;i++)
        {
           f0=f1+f2;
           System.out.println(f0);
          f1=f2;
          f2=f0;
          
        }
    }
}