import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Hall {

    private int hallNo;
    private String hallName;
    private int seatCount;
    private int premiumStart;
    private int premiumEnd;

    private List<Seat> seats;
    private Map<Integer, Seat> seatMap;

    // Constructor
    public Hall(int hallNo, String hallName, int seatCount, int premiumStart, int premiumEnd) {
        this.hallNo = hallNo;
        this.hallName = hallName;
        this.seatCount = seatCount;
        this.premiumStart = premiumStart;
        this.premiumEnd = premiumEnd;

        this.seats = new ArrayList<>();
        this.seatMap = new HashMap<>();

        for (int i = 1; i <= seatCount; i++) {
            Seat seat;
            if (i >= premiumStart && i <= premiumEnd)
                seat = new PremiumSeat(i);
            else
                seat = new Seat(i);
            seats.add(seat);
            seatMap.put(i, seat);
        }
    }

    // Koltuk erişimi
    public Seat getSeatByNumber(int number) {
        return seatMap.get(number);
    }

    // Salon bilgilerini güncelle
    public void resizeHall(int newSeatCount, int newPremiumStart, int newPremiumEnd) {
        this.seatCount = newSeatCount;
        this.premiumStart = newPremiumStart;
        this.premiumEnd = newPremiumEnd;
        seats.clear();
        seatMap.clear();

        for (int i = 1; i <= seatCount; i++) {
            Seat seat;
            if (i >= premiumStart && i <= premiumEnd)
                seat = new PremiumSeat(i);
            else
                seat = new Seat(i);
            seats.add(seat);
            seatMap.put(i, seat);
        }
    }

    // Getters
    public int getHallNo() { return hallNo; }
    public String getHallName() { return hallName; }
    public int getSeatCount() { return seatCount; }

    public int getPremiumStart() {
        return premiumStart;
    }

    public int getPremiumEnd() {
        return premiumEnd;
    }

    public List<Seat> getSeats() { return seats; }
    public Map<Integer, Seat> getSeatMap() { return seatMap; }

    public void emptySeats() {
        System.out.println("------------Boş koltuklar-------------");
        for (Seat s : seats) {
            if (!s.isOccupied()) {
                System.out.println("|" + s + "|");
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Salon No: ").append(hallNo)
                .append("\nSalon Adı: ").append(hallName)
                .append("\nToplam Koltuk: ").append(seatCount)
                .append("\nPremium Koltuklar: ").append(premiumStart)
                .append(" - ").append(premiumEnd)
                .append("\nKoltuk Durumu:\n");

        for (Seat seat : seats) {
            sb.append(seat.toString());
            if (seat instanceof PremiumSeat) sb.append(" ");
            sb.append("\n");
        }
        return sb.toString();
    }
}
