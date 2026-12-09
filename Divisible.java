import java.util.Scanner;
public class Divisible{
    public static void main(String[]str){
        int a,b;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first numbers");
        a=sc.nextInt();
        System.out.print("Enter second numbers");
        b=sc.nextInt();
        System.out.print("is a divisible by b" + (a%b==0));
        // if(a%b==0){
        //     System.out.println("yes");
        // }
        // else{
        //     System.out.println("no");
        // }
        
        
    }
}