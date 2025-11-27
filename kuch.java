import java.util.*;
public class kuch{
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    System.out.println("enter the no. of term");
    int n = sc.nextInt();
    it first = 0 ; secoond = 1;
    System.out.println("series up to n"+n+"");
    for(int i =1;i<=n;i++){
        int next = first +secoond;
        first =second ;
        second = next;
    
    }
    
sc.close();



    }
}