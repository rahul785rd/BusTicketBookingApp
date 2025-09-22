public class Ticket {
    private String passengerName;
    private int busNumber;
    private int seatsBooked;

    public Ticket(String passengerName, int busNumber, int seatsBooked) {
        this.passengerName = passengerName;
        this.busNumber = busNumber;
        this.seatsBooked = seatsBooked;
    }

    public void printTicket() {
        System.out.println("------- Ticket -------");
        System.out.println("Passenger: " + passengerName);
        System.out.println("Bus No: " + busNumber);
        System.out.println("Seats Booked: " + seatsBooked);
        System.out.println("---------------------");
    }

    public int getBusNumber() { return busNumber; }
    public int getSeatsBooked() { return seatsBooked; }
}
