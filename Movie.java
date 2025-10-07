import java.util.*;
class Theatre {
    private String name;
    private String[][] balconySeats;
    private String[][] premiumSeats;
    private String[][] normalSeats;

    Theatre(String name, int balconyRows, int balconyCols,int premiumRows, int premiumCols,int normalRows, int normalCols) {
        this.name = name;
        this.balconySeats = new String[balconyRows][balconyCols];
        this.premiumSeats = new String[premiumRows][premiumCols];
        this.normalSeats  = new String[normalRows][normalCols];
        initializeSeats();
    }

    public String getName() {
        return name;
    }

    private void initializeSeats() {
        fillSeats(balconySeats, "B");
        fillSeats(premiumSeats, "P");
        fillSeats(normalSeats, "N");
    }

    private void fillSeats(String[][] seats, String prefix) {
        int seatNo = 1;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = prefix + seatNo++;
            }
        }
    }
    public void showAllSeats() {
        System.out.println("\n--- " + name + " Theatre Seats ---");
        System.out.println("\nBalcony Seats:");
        printSeats(balconySeats);
        System.out.println("\nPremium Seats:");
        printSeats(premiumSeats);
        System.out.println("\nNormal Seats:");
        printSeats(normalSeats);
    }

    private void printSeats(String[][] seats) {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
					System.out.print(seats[i][j]+"\t");
            }
			System.out.println();
        }
    }
    public void bookSeat(String type, String[] a,Movie m) {
        String[][] seats = switch (type.toLowerCase()) {
            case "balcony" -> balconySeats;
            case "premium" -> premiumSeats;
            case "normal" -> normalSeats;
            default -> null;
        };

        if (seats == null) {
            System.out.println("Invalid seat type!");
            return;
        }

        boolean booked=false;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
				for(int k=0;k<a.length;k++){
                    if(seats[i][j].equalsIgnoreCase(a[k])) {
                        seats[i][j] = "X"; // Mark booked
                        booked = true;
                    }
                }
            }
            
        }

        if (!booked) {
            System.out.println("Seat not available or already booked!");
        }
        else{
            double price=Movie.calculatePrice(m,type,a.length);
             System.out.printf("the total cost is %.4f",price);
             System.out.println(a.length + "Seats booked successfully in " + type + "!");
             PaymentSimulator.payment(price);
        }
    }
}

class TicketBooking {
    static Scanner sc = new Scanner(System.in);

    public static void TheatreBooking(Theatre t,Movie m) {
        Theatre theatre=t;

        int choice;
        do {
            System.out.println("\n--- Ticket Booking System (" + theatre.getName() + ") ---");
            System.out.println("1. Show Seats");
            System.out.println("2. Book Balcony Seat");
            System.out.println("3. Book Premium Seat");
            System.out.println("4. Book Normal Seat");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> theatre.showAllSeats();
                case 2 -> {
                    System.out.print("Enter no of sets to book betwwen(1-4)");
					int n=sc.nextInt();
					if(n<1 || n>4){
						System.out.println("Enter a Valid Number !");
					    n=sc.nextInt();
                    }
					String a[]=new String[n];
					System.out.print("Enter Seat Numbers :");
					for(int i=0;i<n;i++)
						a[i]=sc.next();
                    theatre.bookSeat("Balcony", a,m);
                }
                case 3 -> {
                    System.out.print("Enter no of sets to book betwwen(1-4) :");
					int n1=sc.nextInt();
					if(n1<1 || n1>4){
						System.out.println("Enter a Valid Number :");
					    n1=sc.nextInt();
                    }
					String a1[]=new String[n1];
                    System.out.print("Enter Seat Numbers :");
					for(int i=0;i<n1;i++)
						a1[i]=sc.next();
                    theatre.bookSeat("Premium", a1,m);
                }
                case 4 -> {
                    System.out.print("Enter no of sets to book betwwen(1-4):");
					int n2=sc.nextInt();
					if(n2<1 || n2>4){
						System.out.println("Enter a Valid Number !");
					    n2=sc.nextInt();
                    }
					String a2[]=new String[n2];
                    System.out.print("Enter Seat Numbers :");
					for(int i=0;i<n2;i++)
						a2[i]=sc.next();
                    theatre.bookSeat("Normal", a2,m);
                }
                case 5 -> System.out.println("Thank you for booking at " + theatre.getName() + "!");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }
}
public class Movie{
    static Scanner sc=new Scanner(System.in);
    private String movieName;
    private float duration;
    private Map<String,Double> ticketCategory=new HashMap<>();
    private List<Theatre> list=new ArrayList<>();
    Movie(String name,float duration,double bPrice,double pPrice,double nPrice,List<Theatre> list){
        this.movieName=name;
        this.duration=duration;
        this.ticketCategory.put("Balcony",bPrice);
        this.ticketCategory.put("Premium",pPrice);
        this.ticketCategory.put("Normal",nPrice);
        this.list=list;
    }
    public static void showDetails(Movie m){
        System.out.println("Movie Name :"+m.movieName);
        System.out.println("Movie Duration :"+m.duration+"hours");
    }
    public static double calculatePrice(Movie m,String type,int n){
        return m.ticketCategory.get(type)*n;

    }
    public static void main(String args[]){
        List<Theatre> tlist1 = List.of(
                new Theatre("PVR", 2, 5, 3, 6, 4, 8),
                new Theatre("AMB", 3, 5, 4, 6, 5, 8),
                new Theatre("MYTHRI", 2, 10, 3, 10, 6, 10),
                new Theatre("PVP", 2, 5, 3, 6, 5, 10)
        );

        List<Theatre> tlist2 = List.of(
                new Theatre("ViswaNadh", 2, 5, 3, 6, 4, 8),
                new Theatre("Arjun", 3, 5, 4, 6, 5, 8),
                new Theatre("Sandya", 2, 10, 3, 10, 6, 10),
                new Theatre("Devi", 2, 5, 3, 6, 5, 10)
        );

        List<Theatre> tlist3 = List.of(
                new Theatre("HariHara", 2, 5, 3, 6, 4, 8),
                new Theatre("Hoolywood Boolywood", 3, 5, 4, 6, 5, 8),
                new Theatre("Gokul", 2, 10, 3, 10, 6, 10),
                new Theatre("AAA", 2, 5, 3, 6, 5, 10)
        );

        List<Theatre> tlist4 = List.of(
                new Theatre("Prasad", 2, 5, 3, 6, 4, 8),
                new Theatre("Sudharshan", 3, 5, 4, 6, 5, 8),
                new Theatre("Asian tarakaRama", 2, 10, 3, 10, 6, 10),
                new Theatre("INOx Maheswari", 2, 5, 3, 6, 5, 10)
        );

        // ---------- Create movies ----------
        List<Movie> movies = List.of(
                new Movie("Mirai", 2.50f, 300, 200, 100, tlist1),
                new Movie("Beauty", 2.45f, 350, 250, 150, tlist2),
                new Movie("Mirai 2", 2.35f, 300, 175, 125, tlist3),
                new Movie("Avengers", 2.30f, 250, 200, 100, tlist4)
        );

        B.main(); //Registration Logic

        System.out.println("=== Select Movie ===");
        for (int i = 0; i < movies.size(); i++) {
            Movie m = movies.get(i);
            System.out.printf("%d. %s (%.2f hrs)%n", i + 1, m.movieName, m.duration);
        }

        System.out.print("Movie :");
        int movieNumber=sc.nextInt();
        showDetails(movies.get(movieNumber-1));

        System.out.println("\n=== Select Theatre ===");
        for(int i=0;i<movies.get(movieNumber-1).list.size();i++)
            System.out.println((i+1)+"  "+movies.get(movieNumber-1).list.get(i).getName());
    
        System.out.print("Theatre :");
        int theatreNumber=Movie.sc.nextInt();
        System.out.println(movies.get( movieNumber-1).ticketCategory);
        TicketBooking.TheatreBooking(movies.get( movieNumber-1).list.get(theatreNumber-1),movies.get( movieNumber-1));
    }
}
class Login{
    static Scanner sc = new Scanner(System.in);
    private String uname;
    private String email;
    private String pass;
    private long phone;

    Login(String uname, String email, String pass, long phone) {
        this.uname = uname;
        this.email = email;
        this.pass = pass;
        this.phone = phone;
    }

    void setPass(String pass) {
        this.pass = pass;
    }

    long getPhone() {
        return phone;
    }

    String getEmail() {
        return email;
    }

    String getPass() {
        return pass;
    }

    int otp() {
        int d = (int) (Math.random() * 10000);
        System.out.println("OTP: " + d);
        return d;
    }
}

class B {
    static Login b;

    // ANSI Color codes
    static final String RESET = "\u001B[0m";
    static final String RED = "\u001B[31m";
    static final String GREEN = "\u001B[32m";
    static final String CYAN = "\u001B[36m";
    static final String YELLOW = "\u001B[33m";
    static final String BLUE = "\u001B[34m";
    static final String BOLD = "\u001B[1m";

    // Method to center align text in console
    static void printCenter(String text) {
        int width = 80; // assume console width 80
        int pad = (width - text.length()) / 2;
        String spaces = " ".repeat(Math.max(0, pad));
        System.out.println(spaces + text);
    }

    static void register() {
        printCenter(BOLD + CYAN + "=== REGISTER ===" + RESET);

        System.out.print("Enter Email: ");
        String email = Login.sc.next();
        if(!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")){
            System.out.print("Enter a valid Email :");
            email=Login.sc.next();
        }
        System.out.print("Enter Phone: ");
        long phone = Login.sc.nextLong();
        if(Long.toString(phone).charAt(0)<'6' || Long.toString(phone).length()<10){
            System.out.print("Enter a Valid Phone Number :");
            phone=Login.sc.nextLong();
        }
        System.out.print("Enter Username: ");
        String uname = Login.sc.next();
        System.out.print("Enter A Password with atleast 8 Characters:");
        String pass = Login.sc.next();
        if(pass.length()<8){
            System.out.print("Enter A Password with atleast 8 Characters:");
            pass=Login.sc.next();
        }

        b = new Login(uname, email, pass, phone);
        printCenter(GREEN + "✅ Registered Successfully!" + RESET);

        printCenter("============Now Login To Continue...============================");
        System.out.print("Enter Email or Phone: ");
        String username = Login.sc.next();
        if ((username.charAt(0) >= '6' && username.charAt(0) <= '9' )|| username.length() == 10) {
            login(Long.parseLong(username));
        } else {
            login(username);
        }
    }

    static void login(Long user) {
        if (user == b.getPhone()) {
            System.out.print("Enter Password: ");
            String pas = Login.sc.next();
            if (pas.equals(b.getPass())) {
                printCenter(GREEN + "🎉 Login Successful!" + RESET);
            } else {
                printCenter(RED + "❌ Invalid Password!" + RESET);
                System.out.print("Enter 1 to Reset Password: ");
                int n = Login.sc.nextInt();
                if (n == 1) reset();
            }
        } else {
            System.out.print("Invalid Mobile Number! Enter Correct Mobile Number");
            long n=Login.sc.nextLong();
            login(n);
        }
    }

    static void login(String user) {
        if (user.equals(b.getEmail())) {
            System.out.print("Enter Password: ");
            String pas = Login.sc.next();
            if (pas.equals(b.getPass())) {
                printCenter(GREEN + "🎉 Login Successful!" + RESET);
            } else {
                printCenter(RED + "❌ Invalid Password!" + RESET);
                System.out.print("Enter 1 to Reset Password: ");
                int n = Login.sc.nextInt();
                if (n == 1) reset();
            }
        } else {
            System.out.print("Invalid  Email ! Enter a correct Email ");
            String mail=Login.sc.next();
            login(mail);
        }
    }

    static void reset() {
        System.out.print("Enter Mobile Number to Reset Password: ");
        String mobile = Login.sc.next();
        if (mobile.equals(b.getEmail()) || Long.parseLong(mobile)==b.getPhone()) {
            int d = b.otp();
            System.out.print("Enter OTP: ");
            int d1 = Login.sc.nextInt();
            if (d1 == d) {
                System.out.print("Enter New Password: ");
                String pass = Login.sc.next();
                if(pass.length()<8){
                    System.out.print("Enter A Password with atleast 8 Characters:");
                    pass=Login.sc.next();
                }

                b.setPass(pass);
                printCenter(GREEN + "🔑 Password Reset Successful!" + RESET);

                System.out.print("Enter Phone or Email to Login: ");
                String user = Login.sc.next();
                if (user.charAt(0) >= '6' && user.charAt(0) <= '9' && user.length() == 10)
                   login(Long.parseLong(user));
                else login(user);
            } else {
                printCenter(RED + "❌ Incorrect OTP!" + RESET);
                reset();
            }
        } else {
            printCenter(RED + "❌ Invalid Mobile Number!" + RESET);
            reset();
        }
    }

    public static void main() {
        printCenter(BOLD + YELLOW + "=============================" + RESET);
        printCenter(BOLD + BLUE + "     🎬 RESERVE MY TICKET     " + RESET);
        printCenter(BOLD + YELLOW + "=============================" + RESET);

        printCenter(CYAN + "1. Register" + RESET);
        printCenter(GREEN + "2. Login" + RESET);

        System.out.print("\nEnter Choice: ");
        int n = Login.sc.nextInt();
        if (n == 1)
            register();
        else{
            System.out.println("Please Register First ! Enter 2 to register");
            int n1=Login.sc.nextInt();
            if(n1==2)
                register();
        }
    }
}
interface PaymentMethod {
    void pay(double amount, Scanner scanner);
}
abstract class UPIPayment implements PaymentMethod {
    private final String storedUPIPin = "1234"; // simulated UPI pin

    protected boolean verifyPin(String enteredPin) {
        return storedUPIPin.equals(enteredPin);
    }

    protected boolean isValidUPI(String upiId) {
        // valid if contains @ or is 10-digit mobile number
        if (upiId.contains("@")) return true;
        return upiId.equals(Long.toString(B.b.getPhone()));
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
class PaymentSimulator {
    public static void payment(double amount){
        Scanner scanner = new Scanner(System.in);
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
    }
}

