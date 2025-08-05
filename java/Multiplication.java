
import java.util.Scanner;

public class Multiplication{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int a=input.nextInt();
        int n=input.nextInt();
        for(int i=1;i<=n;i++)
        {
            System.out.println(a+"*"+i+"="+a*i);
        }
    }
}