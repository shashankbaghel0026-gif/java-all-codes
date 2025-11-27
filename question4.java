import java.util.Scanner;
public class question4{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter person's name: ");
        String name = sc.nextLine();
        System.out.print("Enter memberships months months/year: "); 
        String membership = sc.nextLine();
        System.out.println("Person's Name: " + name);
        System.out.println("Memberships months : " + membership);
    }
}