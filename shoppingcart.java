import java.util.Scanner;
public class shoppingcart {
    public static void main(String[] args){
        //SHOPPING CART PROGRAM 
        Scanner sc= new Scanner(System.in);
        String item;
        double price;
        int quantity;
        char currency= '$';
        double total;

        System.out.println("What item would you like to buy?: ");
        item=sc.nextLine();

        System.out.println("What is the price for each?: ");
        price=sc.nextDouble();

        System.out.println("How many would you like?: ");
        quantity=sc.nextInt();

        total=price*quantity;

        System.out.println("you have bought " + quantity + " " + " "+ item );
        System.out.println("Your total is " + currency + " " + total);
        sc.close();
    }
}
