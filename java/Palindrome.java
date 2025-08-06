
import java.util.Scanner;

public class Palindrome{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int last_dig;
        int rev=0;
        int temp=num;
        while(num!=0)
        {
            last_dig=num%10;
            rev=rev*10+last_dig;
            num=num/10;
        }
        if(temp==rev)
        {
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
}