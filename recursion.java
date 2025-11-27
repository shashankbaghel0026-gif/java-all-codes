public class recursion {
    public static int fibo(int num) {
        if(num == 0 || num == 1){
            return num;
        }
        else {
            return fibo(num-1) + fibo(num-2);
        }
    }
    public static void main(String[] args) {
        System.out.println("fibo for #5 : " + fibo(5));
}
    }