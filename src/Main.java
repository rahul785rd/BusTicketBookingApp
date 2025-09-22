import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookingSystem system = new BookingSystem();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nMenu:\n1. Show available buses\n2. Book ticket\n3. Cancel ticket\n4. Exit\nChoose: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 1) {
                system.showAvailableBuses();
            } else if (choice == 2) {
                System.out.print("Enter your name: ");
                String name = scanner.nextLine();
                System.out.print("Enter bus number: ");
                int busNum = scanner.nextInt();
                System.out.print("How many seats to book?: ");
                int seats = scanner.nextInt();
                system.bookTicket(name, busNum, seats);
            } else if (choice == 3) {
                System.out.print("Enter your name: ");
                String name = scanner.nextLine();
                System.out.print("Enter bus number: ");
                int busNum = scanner.nextInt();
                System.out.print("How many seats to cancel?: ");
                int seats = scanner.nextInt();
                system.cancelTicket(name, busNum, seats);
            } else if (choice == 4) {
                System.out.println("Thank you for using the Bus Ticket Booking App!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }
}
