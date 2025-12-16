import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Portfolio pf = new Portfolio();

        while (true) {
            System.out.println("\n1. Add Trade");
            System.out.println("2. Show Holdings");
            System.out.println("3. Export PNL");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            try {
                if (ch == 1) {
                    System.out.print("Enter Symbol: ");
                    String sym = sc.next();
                    System.out.print("Enter Quantity: ");
                    double qty = sc.nextDouble();
                    System.out.print("Enter Buy Price: ");
                    double bp = sc.nextDouble();
                    Trade t = new Trade(sym, qty, bp);
                    pf.addTrade(t);
                    System.out.println("Trade added!");
                } else if (ch == 2) {
                    pf.showHoldings();
                } else if (ch == 3) {
                    pf.exportPNL();
                } else if (ch == 4) {
                    System.out.println("Thank you!");
                    break;
                } else {
                    System.out.println("Invalid choice!");
                }
            } catch (InvalidTradeException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }
}