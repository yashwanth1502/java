
import java.util.Scanner;

public class Additionofnumbers{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum=0;
        System.out.println("enter the value x to exit");
        while (true) { 
             String value=sc.nextLine();
             if(value.equals("x")){
                break;
             }
             int number=Integer.parseInt(value);
             sum+=number;
        }
        System.out.println(sum);
       

    }
}