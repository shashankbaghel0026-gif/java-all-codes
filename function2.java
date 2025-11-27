public class function2 {
    double balance = 1000;
    void deposite (int amount){
        balance += amount;
        showbalance();
    }
    void withDraw(int amount){
        if ( balance < amount){
            System.out.println("insufficiant balance");
        }
        else{
            System.out.println("withdraw successful");
            balance -= amount;
        }
        showbalance();
    }
    void showbalance(){
        System.out.println("balance is = " + balance);
        
    }
    public static void main(String[] args) {
        function2 acc1 = new function2();
        System.out.println("user1");
        acc1.deposite(500);
        acc1.withDraw(200);
        

         function2 acc2 = new function2();
         System.out.println("user2");
        acc2.deposite(100);
        acc2.withDraw(360);

        function2  acc3 = new function2();
         System.out.println("user3");
        acc3.deposite(50);
        acc3.withDraw(900);
    }
    
    }