import java.util.Scanner;

public class BookTicket {

    public static void book() {
        Scanner sc = new Scanner(System.in);
        MovieDAO dao = new MovieDAO();

        System.out.print("Movie ID: ");
        int id = sc.nextInt();

        System.out.print("Seats to Book: ");
        int seats = sc.nextInt();

        if (dao.bookTicket(id, seats)) {
            System.out.println("🎟️ Ticket Booked Successfully");
        } else {
            System.out.println("❌ Booking Failed (Not Enough Seats)");
        }
    }
}
