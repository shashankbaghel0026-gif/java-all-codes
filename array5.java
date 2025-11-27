import java.util.Scanner;
public class array5{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
        }

        int count = 0;
        for (int stairs : a) {
            if (stairs % 3 == 0) {
                count++;
            }
        }

        System.out.println( "no. of houses =" +count);
    }
}