import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n🎬 Movie Ticket Booking");
            System.out.println("1. Add Movie");
            System.out.println("2. Book Ticket");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    AddMovie.addMovie();
                    break;
                case 2:
                    BookTicket.book();
                    break;
                case 3:
                    System.out.println("Bye 👋");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
