import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Session {

    private Movie movie;
    private Hall hall;
    private LocalDateTime dateTime;
    private List<Seat> seats;
    private double basePrice;
    private static final double PREMIUM_EXTRA = 30.0;

    public Session(Movie movie, Hall hall, LocalDateTime dateTime, double basePrice) {
        this.movie = movie;
        this.hall = hall;
        this.dateTime = dateTime;
        this.basePrice = basePrice;
        this.seats = new ArrayList<>();

        for (int i = 1; i <= hall.getSeatCount(); i++) {
            Seat seat;
            if (i >= hall.getPremiumStart() && i <= hall.getPremiumEnd()) {
                seat = new PremiumSeat(i);
            } else {
                seat = new Seat(i);
            }
            seats.add(seat);
        }
    }

    public ReservationResult reserveSeat(int seatNumber, User user, double paidAmount) {

        if (seatNumber <= 0 || seatNumber > hall.getSeatCount()) {
            return ReservationResult.INVALID_SEAT;
        }

        Seat seat = seats.get(seatNumber - 1);

        if (seat.isOccupied()) {
            return ReservationResult.ALREADY_RESERVED;
        }

        if (movie.getMinimumAge() > user.getAge()) {
            return ReservationResult.AGE_RESTRICTED;
        }

        double seatPrice = calculateSeatPrice(seat);

        if (paidAmount < seatPrice) {
            return ReservationResult.INSUFFICIENT_PAYMENT;
        }

        seat.assignUser(user);
        return ReservationResult.SUCCESS;
    }

    public CancelResult cancelSeat(int seatNumber) {

        if (seatNumber <= 0 || seatNumber > hall.getSeatCount()) {
            return CancelResult.INVALID_SEAT;
        }

        Seat seat = seats.get(seatNumber - 1);

        if (!seat.isOccupied()) {
            return CancelResult.ALREADY_EMPTY;
        }

        seat.removeUser();
        return CancelResult.SUCCESS;
    }

    public double calculateSeatPrice(Seat seat) {
        if (seat instanceof PremiumSeat) {
            return basePrice + PREMIUM_EXTRA;
        }
        return basePrice;
    }

    public Movie getMovie() { return movie; }

    public Hall getHall() { return hall; }

    public LocalDateTime getDateTime() { return dateTime; }

    public List<Seat> getSeats() { return seats; }

    public double getBasePrice() { return basePrice; }

    public LocalDateTime getFinishTime() {
        return dateTime.plusMinutes(movie.getDuration() + 15);
    }
    //----------------HESAP İŞLERİ--------------------
    public double getTotalRevenue() {
        double total = 0;

        for (Seat seat : seats) {
            if (seat.isOccupied()) {
                total += calculateSeatPrice(seat);
            }
        }

        return total;
    }

    public double getNormalRevenue() {
        double total = 0;

        for (Seat seat : seats) {
            if (seat.isOccupied() && !(seat instanceof PremiumSeat)) {
                total += calculateSeatPrice(seat);
            }
        }

        return total;
    }

    public double getPremiumRevenue() {
        double total = 0;

        for (Seat seat : seats) {
            if (seat.isOccupied() && seat instanceof PremiumSeat) {
                total += calculateSeatPrice(seat);
            }
        }

        return total;
    }
    public int getSoldSeatCount() {
        int count = 0;

        for (Seat seat : seats) {
            if (seat.isOccupied()) {
                count++;
            }
        }

        return count;
    }












    @Override
    public String toString() {
        return "Film: " + movie.getMovieName()
                + " | Salon: " + hall.getHallNo()
                + " | Tarih: " + dateTime;
    }
}
