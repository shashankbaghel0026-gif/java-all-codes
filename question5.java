import java.util.Scanner;
public class question5{
    public static void main(String[]args){
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter first score: "); 
        int first = sc.nextInt();
        System.out.print("Enter second  score: "); 
        int second = sc.nextInt();
        System.out.print("Enter third  score: "); 
        int third = sc.nextInt();

        if((first>second)&&(second>third))
        {
      System.out.println("second highest score: " + second);
    }
        else {
        System.out.println("fail");
        }
    }
}