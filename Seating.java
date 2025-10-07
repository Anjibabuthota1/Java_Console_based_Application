import java.util.Scanner;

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

    // Initialize all seats with seat numbers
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

    // Show all seats of this theatre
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
        for (String[] row : seats) {
            for (String seat : row) {
                System.out.print(seat + "\t");
            }
            System.out.println();
        }
    }

    // Book a seat
    public void bookSeat(String type, String seatNo) {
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

        boolean booked = false;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j].equalsIgnoreCase(seatNo)) {
                    seats[i][j] = "X"; // Mark booked
                    booked = true;
                    System.out.println("Seat " + seatNo + " booked successfully in " + type + "!");
                    break;
                }
            }
        }

        if (!booked) {
            System.out.println("Seat not available or already booked!");
        }
    }
}

public class TicketBooking {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Create one theatre (can create more later)
        Theatre theatre = new Theatre("PVR", 2, 5, 3, 6, 4, 8);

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
                    theatre.showAllSeats();
                    System.out.print("Enter Balcony Seat No to book: ");
                    theatre.bookSeat("Balcony", sc.next());
                }
                case 3 -> {
                    theatre.showAllSeats();
                    System.out.print("Enter Premium Seat No to book: ");
                    theatre.bookSeat("Premium", sc.next());
                }
                case 4 -> {
                    theatre.showAllSeats();
                    System.out.print("Enter Normal Seat No to book: ");
                    theatre.bookSeat("Normal", sc.next());
                }
                case 5 -> System.out.println("Thank you for booking at " + theatre.getName() + "!");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }
}
