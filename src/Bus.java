public class Bus {
    private int busNumber;
    private int totalSeats;
    private int availableSeats;

    public Bus(int busNumber, int totalSeats) {
        this.busNumber = busNumber;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    public int getBusNumber() { return busNumber; }
    public int getAvailableSeats() { return availableSeats; }
    public boolean bookSeat(int seats) {
        if (seats <= availableSeats) {
            availableSeats -= seats;
            return true;
        }
        return false;
    }
    public void cancelSeat(int seats) {
        availableSeats += seats;
        if (availableSeats > totalSeats) availableSeats = totalSeats;
    }
}
