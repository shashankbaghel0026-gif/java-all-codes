import java.util.Scanner;

class recuesion1{
    public static int Sum(int number) {
        if (number == 1) {
            return 1;
        } else {
            return number + Sum(number - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number = ");
        int number = sc.nextInt();
        int sum = Sum(number);
        System.out.println("The sum of the first " + number + " natural numbers is: " + sum);
    }
}





