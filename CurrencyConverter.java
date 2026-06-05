import java.util.Scanner;

public class CurrencyConverter {

    // Fixed exchange rates as of 2026 - Base: USD
    public static double convertCurrency(double amount, int from, int to) {
        double[] rates = {1.0, 83.5, 0.92, 0.79};
        // Index: 0=USD, 1=INR, 2=EUR, 3=GBP

        // Convert to USD first, then to target currency
        double usdAmount = amount / rates[from];
        return usdAmount * rates[to];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("💱 WELCOME TO CODSOFT CURRENCY CONVERTER 💱");

        String[] currencies = {"USD - US Dollar", "INR - Indian Rupee", "EUR - Euro", "GBP - British Pound"};

        System.out.println("\n======= CURRENCY OPTIONS =======");
        for(int i = 0; i < currencies.length; i++) {
            System.out.println((i+1) + ". " + currencies[i]);
        }
        System.out.println("================================");

        // Get base currency
        System.out.print("Select BASE currency (1-4): ");
        int fromCurrency = sc.nextInt() - 1;

        // Get target currency
        System.out.print("Select TARGET currency (1-4): ");
        int toCurrency = sc.nextInt() - 1;

        // Validate input
        if(fromCurrency < 0 || fromCurrency > 3 || toCurrency < 0 || toCurrency > 3) {
            System.out.println("❌ Invalid currency selection!");
            sc.close();
            return;
        }

        // Get amount
        System.out.print("Enter amount to convert: ");
        double amount = sc.nextDouble();

        if(amount <= 0) {
            System.out.println("❌ Invalid amount!");
            sc.close();
            return;
        }

        // Convert
        double convertedAmount = convertCurrency(amount, fromCurrency, toCurrency);

        // Display result
        String[] symbols = {"$", "₹", "€", "£"};
        System.out.println("\n======= CONVERSION RESULT =======");
        System.out.println(symbols[fromCurrency] + amount + " " + currencies[fromCurrency].substring(0,3) +
                         " = " + symbols[toCurrency] + String.format("%.2f", convertedAmount) +
                         " " + currencies[toCurrency].substring(0,3));
        System.out.println("=================================");
        System.out.println("🙏 Thank you for using CODSOFT Converter!");

        sc.close();
    }
}