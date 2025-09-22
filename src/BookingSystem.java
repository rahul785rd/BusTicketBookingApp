import java.util.*;

public class BookingSystem {
    private List<Bus> buses = new ArrayList<>();
    private List<Ticket> tickets = new ArrayList<>();

    public BookingSystem() {
        buses.add(new Bus(101, 30));     // Example buses
        buses.add(new Bus(202, 40));
        buses.add(new Bus(303, 50));
    }

    public void showAvailableBuses() {
        System.out.println("Available Buses:");
        for (Bus bus : buses) {
            System.out.println("Bus No: " + bus.getBusNumber() + ", Seats: " + bus.getAvailableSeats());
        }
    }

    public void bookTicket(String name, int busNumber, int seats) {
        for (Bus bus : buses) {
            if (bus.getBusNumber() == busNumber) {
                if (bus.bookSeat(seats)) {
                    Ticket ticket = new Ticket(name, busNumber, seats);
                    tickets.add(ticket);
                    System.out.println("Booking successful!");
                    ticket.printTicket();
                } else {
                    System.out.println("Not enough seats available.");
                }
                return;
            }
        }
        System.out.println("Bus not found.");
    }

    public void cancelTicket(String name, int busNumber, int seats) {
        Iterator<Ticket> it = tickets.iterator();
        while (it.hasNext()) {
            Ticket ticket = it.next();
            if (ticket.getBusNumber() == busNumber && ticket.getSeatsBooked() == seats) {
                for (Bus bus : buses) {
                    if (bus.getBusNumber() == busNumber) {
                        bus.cancelSeat(seats);
                        System.out.println("Cancelled for " + name);
                        it.remove();
                        return;
                    }
                }
            }
        }
        System.out.println("Ticket not found.");
    }
}
