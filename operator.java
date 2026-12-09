import java.util.Scanner;
public class operator{
    public static void main(String[]str){
        int a;
        int b;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter two numbers:");
        a=sc.nextInt();
        b=sc.nextInt();
        System.out.println("add is " + (a + b));
        System.out.println("sub is " + (a - b));
        System.out.println("mul is " + (a * b));
        System.out.println("div is"+ (a/b));
        System.out.println("mod is" + (a%b));
    }
}