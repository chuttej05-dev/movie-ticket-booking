import java.util.Scanner;

public class AddMovie {

    public static void addMovie() {
        Scanner sc = new Scanner(System.in);
        MovieDAO dao = new MovieDAO();

        System.out.print("Movie Name: ");
        String name = sc.nextLine();

        System.out.print("Show Time: ");
        String time = sc.nextLine();

        System.out.print("Total Seats: ");
        int seats = sc.nextInt();

        if (dao.addMovie(name, time, seats)) {
            System.out.println("✅ Movie Added Successfully");
        } else {
            System.out.println("❌ Failed to Add Movie");
        }
    }
}
