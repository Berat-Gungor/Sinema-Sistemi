public class Seat {

    private int seatNumber;
    private boolean occupied;
    private User user;

    public Seat(int seatNumber) {
        this.seatNumber = seatNumber;
        this.occupied = false;
        this.user = null;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public boolean assignUser(User user) {
        if (!occupied) {
            this.user = user;
            this.occupied = true;
            return true;
        }
        return false;
    }

    public User getUser() {
        return user;
    }

    public boolean removeUser() {
        if (occupied) {
            this.user = null;
            this.occupied = false;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Koltuk No: " + seatNumber +
                " | Durum: " + (occupied ? "DOLU" : "BOŞ");
    }
}
