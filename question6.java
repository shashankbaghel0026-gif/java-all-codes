import java.util.Scanner;
public class question6{
    public static void main(String[]args){
         Scanner sc = new Scanner(System.in);
         System.out.print("enter temp :");
         int a = sc.nextInt();

         if(a>40){
            System.out.println("unsafe");
         }
else if (a>0){
    System.out.println("safe");
}
else if (a<40){
    System.out.println("safe");
}
else if(a<=0){
System.out.println("unsafe");
}

}
}