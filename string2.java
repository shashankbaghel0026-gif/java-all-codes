import java.util.Scanner;
public class string2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();
        int sum = a.length() + b.length();
        System.out.println("Sum of length of two string is = " + sum);
       
        String str1 = Character.toUpperCase(a.charAt(0)) + a.substring(1);
        String str2 = Character.toUpperCase(b.charAt(0)) + b.substring(1);
        System.out.println(str1 + " " + str2);

         if(a.compareTo(b) > 0){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }

}