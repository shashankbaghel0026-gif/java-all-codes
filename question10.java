public class question10 {

    public static void main(String[] args) {
        int n = 10;
        int a = 0;
        int b = 1;

        System.out.print("Fibonacci Series: " + a + ", " + b);

        for (int i = 0; i < n; i++) {
            int nextTerm = a + b;
            System.out.print(", " + nextTerm);
            a = b;
            b = nextTerm;
        }
    }
}