import java.util.Scanner;

public class v_shoppingCart {
    public static void main(String[] args) {
        //SHOPPING CART PROGRAM
        
        Scanner scanner = new Scanner(System.in);
        
        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;
        
        System.out.print("What item would you like to buy?: ");
        item = scanner.nextLine();
        
        System.out.print("Enter the price: ");
        price = scanner.nextDouble();
        
        System.out.print("Enter the quantity: ");
        quantity = scanner.nextInt();
        
        total = quantity * price;
        
        System.out.println("\nYou have bought " + quantity + " " + item + "/s");
        System.out.println("Your total is " + currency + total);
        scanner.close();
    }
}