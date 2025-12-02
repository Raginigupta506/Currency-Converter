import java.util.Scanner;

public class CurrencyConverter {
    // Conversion functions
    public static double usdToRupee(double usd) {
        return usd * 83.0; // Example rate: 1 USD = 83 INR
    }

    public static double rupeeToUsd(double rupee) {
        return rupee / 83.0; // Example rate: 1 INR = 0.012 USD
    }

    public static double euroToRupee(double euro) {
        return euro * 88.0; // Example rate: 1 EURO = 88 INR
    }

    public static double rupeeToEuro(double rupee) {
        return rupee / 88.0; // Example rate: 1 INR = 0.011 EURO
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("====== Currency Converter ======");
        System.out.println("1. USD to Rupee");
        System.out.println("2. Rupee to USD");
        System.out.println("3. Euro to Rupee");
        System.out.println("4. Rupee to Euro");
        System.out.print("Enter your choice (1–4): ");
        int choice = scanner.nextInt();

        double amount, result;

        switch (choice) {
            case 1:
                System.out.print("Enter amount in USD: ");
                amount = scanner.nextDouble();
                result = usdToRupee(amount);
                System.out.println("Converted amount in Rupee: ₹" + result);
                break;

            case 2:
                System.out.print("Enter amount in Rupee: ");
                amount = scanner.nextDouble();
                result = rupeeToUsd(amount);
                System.out.println("Converted amount in USD: $" + result);
                break;

            case 3:
                System.out.print("Enter amount in Euro: ");
                amount = scanner.nextDouble();
                result = euroToRupee(amount);
                System.out.println("Converted amount in Rupee: ₹" + result);
                break;

            case 4:
                System.out.print("Enter amount in Rupee: ");
                amount = scanner.nextDouble();
                result = rupeeToEuro(amount);
                System.out.println("Converted amount in Euro: €" + result);
                break;

            default:
                System.out.println("Invalid choice! Please select between 1–4.");
        }

        scanner.close();
    }
}