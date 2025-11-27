import java.util.Scanner;
public class question7{
    public static void main(String[]args){
         Scanner sc = new Scanner(System.in);
         System.out.print("enter temp :");
         int a = sc.nextInt();
    
    if((a%400==0)||(a%4==0)&&(a%100!=0)){
            System.out.println("schedule event");
        }
        else{
            System.out.println("no event this year");
        }
    }
    }