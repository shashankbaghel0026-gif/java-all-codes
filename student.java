import java.util.Scanner;
public class student{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student's name: ");
        String name = sc.nextLine();
        System.out.print("Enter student's age: "); 
        int age = sc.nextInt();
        System.out.print("Enter student's garde: ");
        double garde = sc.nextDouble();
        System.out.println("Student's Name: " + name);
        System.out.println("Student's Age: " + age);
        System.out.print("Student's garde " + String.format("%.2f", garde));
        sc.close();

    }
}