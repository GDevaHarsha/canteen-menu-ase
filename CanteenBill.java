
import java.util.Scanner;

public class CanteenBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, c;
        double total = 0;
        double tax = 0;
        int x = 100;

        System.out.println("===== Canteen Menu =====");
        System.out.println("1. Sandwich - Rs. 50");
        System.out.println("2. Burger   - Rs. 80");
        System.out.println("3. Tea      - Rs. 15");

        System.out.print("Enter number of sandwiches: ");
        a = sc.nextInt();

        System.out.print("Enter number of burgers: ");
        b = sc.nextInt();

        System.out.print("Enter number of teas: ");
        c = sc.nextInt();

        total = (a * 50) + (b * 80) + (c * 15);

        if (total > 500) {
            total = total - (total * 0.10);
        }

        tax = total * 0.05;

        System.out.println("===== Canteen Bill =====");
        System.out.println("Sandwich Amount: Rs. " + (a * 50));
        System.out.println("Burger Amount: Rs. " + (b * 80));
        System.out.println("Tea Amount: Rs. " + (c * 15));
        System.out.println("Subtotal: Rs. " + total);
        System.out.println("Tax: Rs. " + tax);
        System.out.println("Final Bill: Rs. " + (total + tax));
    }
}
