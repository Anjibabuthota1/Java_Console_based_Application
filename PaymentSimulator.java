import java.util.*;
import java.util.regex.*;
interface PaymentMethod {
    void pay(double amount, Scanner scanner);
}

// ---------- UPI PAYMENT ----------
abstract class UPIPayment implements PaymentMethod {
    private final String storedUPIPin = "1234"; // simulated UPI pin

    protected boolean verifyPin(String enteredPin) {
        return storedUPIPin.equals(enteredPin);
    }

    protected boolean isValidUPI(String upiId) {
        // valid if contains @ or is 10-digit mobile number
        if (upiId.contains("@")) return true;
        return upiId.matches("\\d{10}");
    }

    @Override
    public void pay(double amount, Scanner scanner) {
        String upiId;
        do {
            System.out.print("Enter your UPI ID or Mobile Number: ");
            upiId = scanner.nextLine();
            if (!isValidUPI(upiId)) {
                System.out.println("Invalid UPI ID/Mobile. Try again.");
            }
        } while (!isValidUPI(upiId));

        String pin;
        do {
            System.out.print("Enter your 4-digit UPI PIN: ");
            pin = scanner.nextLine();
            if (!verifyPin(pin)) {
                System.out.println("Wrong PIN. Try again.");
            }
        } while (!verifyPin(pin));

        System.out.println(getAppName() + ": Rs." + amount + " payment successful!");
    }

    protected abstract String getAppName();
}

class GPay extends UPIPayment {
    protected String getAppName() { return "GPay"; }
}
class PhonePe extends UPIPayment {
    protected String getAppName() { return "PhonePe"; }
}
class Paytm extends UPIPayment {
    protected String getAppName() { return "Paytm"; }
}

// ---------- CARD PAYMENT ----------
class CardPayment implements PaymentMethod {
    private final Random random = new Random();

    private boolean isValidCardNumber(String cardNumber) {
        return cardNumber.matches("\\d{16}");
    }

    private boolean isValidExpiry(String expiry) {
        // format MM/YYYY
        if (!expiry.matches("\\d{2}/\\d{4}")) return false;
        String[] parts = expiry.split("/");
        int month = Integer.parseInt(parts[0]);
        int year = Integer.parseInt(parts[1]);

        if (month < 1 || month > 12) return false;

        Calendar now = Calendar.getInstance();
        int currentYear = now.get(Calendar.YEAR);
        int currentMonth = now.get(Calendar.MONTH) + 1;

        return (year > currentYear) || (year == currentYear && month >= currentMonth);
    }

    @Override
    public void pay(double amount, Scanner scanner) {
        String cardNumber;
        do {
            System.out.print("Enter 16-digit Card Number: ");
            cardNumber = scanner.nextLine();
            if (!isValidCardNumber(cardNumber)) {
                System.out.println("Invalid Card Number. Try again.");
            }
        } while (!isValidCardNumber(cardNumber));

        String expiry;
        do {
            System.out.print("Enter Expiry Date (MM/YYYY): ");
            expiry = scanner.nextLine();
            if (!isValidExpiry(expiry)) {
                System.out.println("Invalid Expiry Date! Try again.");
            }
        } while (!isValidExpiry(expiry));

        System.out.print("Enter CVV (3 digits): ");
        String cvv = scanner.nextLine();

        System.out.print("Enter Mobile Number: ");
        String mobile = scanner.nextLine();

        // Generate 4-digit OTP
        int otp = 1000 + random.nextInt(9000);
        System.out.println("Generated OTP: " + otp);

        System.out.print("Enter OTP: ");
        int enteredOtp = scanner.nextInt();
        scanner.nextLine(); // clear buffer

        if (enteredOtp == otp) {
            System.out.println("Card Payment of Rs." + amount + " successful!");
        } else {
            System.out.println("Wrong OTP. Payment failed.");
        }
    }
}

class CreditCard extends CardPayment {}
class DebitCard extends CardPayment {}

// ---------- MAIN ----------
public class PaymentSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter payment amount (Rs.): ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        if (amount <= 0) {
            System.out.println("Invalid amount. Must be greater than 0.");
            scanner.close();
            return;
        }

        boolean success = false;

        while (!success) {
            System.out.println("\nSelect payment method:");
            System.out.println("1. GPay");
            System.out.println("2. PhonePe");
            System.out.println("3. Paytm");
            System.out.println("4. Credit Card");
            System.out.println("5. Debit Card");
            System.out.print("Choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            PaymentMethod payment = null;

            switch (choice) {
                case 1: payment = new GPay(); break;
                case 2: payment = new PhonePe(); break;
                case 3: payment = new Paytm(); break;
                case 4: payment = new CreditCard(); break;
                case 5: payment = new DebitCard(); break;
                default:
                    System.out.println("Invalid option. Try again.");
                    continue;
            }

            payment.pay(amount, scanner);
            success = true;
        }

        scanner.close();
    }
}