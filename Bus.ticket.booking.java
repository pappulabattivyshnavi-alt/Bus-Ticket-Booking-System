
import java.util.Scanner;

public class BusTicketBooking {

    static String passengerName;
    static String busName;
    static int seatNumber;
    static boolean booked = false;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== BUS TICKET BOOKING SYSTEM =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    if (!booked) {
                        System.out.print("Enter Passenger Name: ");
                        passengerName = sc.nextLine();

                        System.out.print("Enter Bus Name: ");
                        busName = sc.nextLine();

                        System.out.print("Enter Seat Number: ");
                        seatNumber = sc.nextInt();

                        booked = true;
                        System.out.println("Ticket Booked Successfully!");
                    } else {
                        System.out.println("Seat already booked!");
                    }
                    break;

                case 2:
                    if (booked) {
                        System.out.println("\nPassenger: " + passengerName);
                        System.out.println("Bus: " + busName);
                        System.out.println("Seat Number: " + seatNumber);
                    } else {
                        System.out.println("No booking found!");
                    }
                    break;

                case 3:
                    if (booked) {
                        booked = false;
                        System.out.println("Ticket Cancelled Successfully!");
                    } else {
                        System.out.println("No ticket to cancel!");
                    }
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
