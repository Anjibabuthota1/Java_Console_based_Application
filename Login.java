import java.util.Scanner;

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
        if (username.charAt(0) >= '6' && username.charAt(0) <= '9' && username.length() == 10) {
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
            System.out.print("Enter Correct Mobile");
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
            System.out.print("Enter correct email ");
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
                b.setPass(Login.sc.next());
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

    public static void main(String args[]) {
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
