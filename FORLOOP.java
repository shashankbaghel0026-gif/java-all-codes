import java.util.Scanner;
public class FORLOOP {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the days :");
        int n = sc.nextInt();
        int coins =0;
        for(int i=1;i<=n;i++){
            coins +=i*i;
        }

    System.out.print("the total charity amount :" + coins);
    sc.close();
}
}
