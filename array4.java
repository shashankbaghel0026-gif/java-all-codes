public class array4 {
    public static void main(String[] args) {
        int[] arr = { 23, 4, 8, 29, 6};

        System.out.print("even numbers =  ");
        for (int num : arr) {
            if (num % 2 == 0) {
                System.out.print(num + " ");
            }
        }
    }
}