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
    public void bookSeat(String type, String[] a) {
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
				for(int k=0;k<a.length;k++)
                if (seats[i][j].equalsIgnoreCase(a[k])) {
                    seats[i][j] = "X"; // Mark booked
                    booked = true;
                    System.out.println("Seat " + a[k] + " booked successfully in " + type + "!");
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
                    System.out.print("Enter no of sets to book betwwen(1-4)");
					int n=sc.nextInt();
					if(n<1 || n>4)
						System.out.println("Enter a Valid Number");
					n=sc.nextInt();
					String a[]=new String[n];
					System.out.println("enter seat numbers");
					for(int i=0;i<n;i++)
						a[i]=sc.next();
                    theatre.bookSeat("Balcony", a);
                }
                case 3 -> {
                    theatre.showAllSeats();
                    System.out.print("Enter no of sets to book ");
					int n1=sc.nextInt();
					if(n1<1 || n1>4)
						System.out.println("Enter a Valid Number");
					n1=sc.nextInt();
					String a1[]=new String[n1];
					for(int i=0;i<n1;i++)
						a1[i]=sc.next();
                    theatre.bookSeat("Premium", a1);
                }
                case 4 -> {
                    theatre.showAllSeats();
                    System.out.print("Enter no of sets to book ");
					int n2=sc.nextInt();
					if(n2<1 || n2>4)
						System.out.println("Enter a Valid Number");
					n2=sc.nextInt();
					String a2[]=new String[n2];
					for(int i=0;i<n2;i++)
						a2[i]=sc.next();
                    theatre.bookSeat("Normal", a2);
                }
                case 5 -> System.out.println("Thank you for booking at " + theatre.getName() + "!");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }
}
