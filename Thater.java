import java.util.*;

// ---------------------- TicketCategory Class ----------------------
class TicketCategory {
    private String name;
    private int seats;
    private double price;

    TicketCategory(String name, int seats, double price) {
        this.name = name;
        this.seats = seats;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getSeats() {
        return seats;
    }

    public double getPrice() {
        return price;
    }

    public void bookSeats(int count) {
        if (count <= seats) {
            seats -= count;
        } else {
            System.out.println("Not enough seats available!");
        }
    }
}

// ---------------------- Movie Class ----------------------
class Movie {
    private String title;
    private float duration;

    Movie(String title, float duration) {
        this.title = title;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public float getDuration() {
        return duration;
    }
}

// ---------------------- Theater Class ----------------------
class Theater {
    private String name;
    private Map<String, TicketCategory> ticketCategories;
    private List<Movie> moviesList;
    private static Scanner sc = new Scanner(System.in);

    Theater(String name, int balconySeats, int premiumSeats, int normalSeats) {
        this.name = name;
        this.ticketCategories = new LinkedHashMap<>();
        this.moviesList = new ArrayList<>();

        ticketCategories.put("Balcony", new TicketCategory("Balcony", balconySeats, 300.0));
        ticketCategories.put("Premium", new TicketCategory("Premium", premiumSeats, 200.0));
        ticketCategories.put("Normal", new TicketCategory("Normal", normalSeats, 100.0));
    }

    // Add a movie
    public void addMovie(Movie movie) {
        moviesList.add(movie);
    }

    // Show movie details
    public void showMovies() {
        System.out.println("\nMovies playing in " + name + ":");
        for (int i = 0; i < moviesList.size(); i++) {
            Movie m = moviesList.get(i);
            System.out.println((i + 1) + ". " + m.getTitle() + " (" + m.getDuration() + " hrs)");
        }
    }

    // Show seat availability
    public void showSeats() {
        System.out.println("\nAvailable seats:");
        for (TicketCategory cat : ticketCategories.values()) {
            System.out.println(cat.getName() + " : " + cat.getSeats() + " seats (Price: ₹" + cat.getPrice() + ")");
        }
    }

    // Handle booking
    public void bookTicket() {
        showMovies();
        System.out.println("Select Movie Number: ");
        int movieChoice = sc.nextInt();

        if (movieChoice < 1 || movieChoice > moviesList.size()) {
            System.out.println("Invalid movie choice!");
            return;
        }

        Movie selectedMovie = moviesList.get(movieChoice - 1);
        System.out.println("\nYou selected: " + selectedMovie.getTitle());

        showSeats();
        System.out.println("Select Category: \n1. Balcony \n2. Premium \n3. Normal");
        int catChoice = sc.nextInt();

        String category = switch (catChoice) {
            case 1 -> "Balcony";
            case 2 -> "Premium";
            case 3 -> "Normal";
            default -> null;
        };

        if (category == null) {
            System.out.println("Invalid category!");
            return;
        }

        System.out.println("Enter number of tickets (1 to 4): ");
        int count = sc.nextInt();

        if (count < 1 || count > 4) {
            System.out.println("❌ You can only book between 1 and 4 tickets.");
            return;
        }

        TicketCategory cat = ticketCategories.get(category);
        if (cat.getSeats() < count) {
            System.out.println("❌ Not enough seats available!");
            return;
        }

        double totalPrice = cat.getPrice() * count;
        cat.bookSeats(count);

        System.out.println("✅ Booking Confirmed!");
        System.out.println("Movie: " + selectedMovie.getTitle());
        System.out.println("Category: " + category);
        System.out.println("Tickets: " + count);
        System.out.printf("Total Price: ₹%.2f%n", totalPrice);
    }
}

// ---------------------- Main Class ----------------------
public class Main {
    public static void main(String[] args) {
        Theater theater = new Theater("PVR Cinemas", 50, 100, 75);

        theater.addMovie(new Movie("Mirai", 2.50f));
        theater.addMovie(new Movie("Beauty", 2.45f));
        theater.addMovie(new Movie("Spirited Away", 2.35f));
        theater.addMovie(new Movie("Avengers: Endgame", 3.0f));

        while (true) {
            theater.bookTicket();
            System.out.println("\nEnter 1 to continue booking, 0 to exit:");
            int choice = new Scanner(System.in).nextInt();
            if (choice == 0) break;
        }
    }
}
