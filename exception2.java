
class OutOfStockException extends Exception {
    public OutOfStockException(String message) {
        super(message);
    }
}


class Product {
    String name;
    int stock;

    Product(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

 
    void buyProduct(int quantity) throws OutOfStockException {
        if (quantity > stock) {
          
            throw new OutOfStockException("Sorry! Only " + stock + " " + name + "(s) available in stock.");
        } else {
            stock -= quantity;
            System.out.println("Order confirmed! You bought " + quantity + " " + name + "(s).");
            System.out.println("Remaining stock: " + stock);
        }
    }
}


public class ShoppingApp {
    public static void main(String[] args) {
        Product product = new Product("Laptop", 5);

        try {
            product.buyProduct(7);  
        } catch (OutOfStockException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        System.out.println("\nTrying again with smaller quantity...");
        try {
            product.buyProduct(3);
        } catch (OutOfStockException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
