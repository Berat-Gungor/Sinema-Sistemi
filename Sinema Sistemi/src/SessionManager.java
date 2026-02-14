import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class SessionManager {

    private List<Session> sessions = new ArrayList<>();
    private static final int BREAK_MINUTES = 15;
    private static final int EMPTY_HALL_MINUTES = 60;

    public boolean addSession(Session newSession) {

        for (Session s : sessions) {

            if (s.getHall().getHallNo() != newSession.getHall().getHallNo())
                continue;

            LocalDateTime sStart = s.getDateTime();
            LocalDateTime sEnd = sStart.plusMinutes(
                    s.getMovie().getDuration() + BREAK_MINUTES + EMPTY_HALL_MINUTES);

            LocalDateTime newStart = newSession.getDateTime();
            LocalDateTime newEnd = newStart.plusMinutes(
                    newSession.getMovie().getDuration() + BREAK_MINUTES + EMPTY_HALL_MINUTES);

            if (!newEnd.isBefore(sStart) && !newStart.isAfter(sEnd)) {
                return false;
            }
        }

        sessions.add(newSession);
        return true;
    }

    public boolean removeSession(int movieId, LocalDateTime dateTime) {

        Iterator<Session> it = sessions.iterator();

        while (it.hasNext()) {
            Session s = it.next();

            if (s.getMovie().getId() == movieId &&
                    s.getDateTime().equals(dateTime)) {

                it.remove();
                return true;
            }
        }

        return false;
    }

    public List<Session> getSessions() {
        return sessions;
    }

    public double getDailyRevenue(LocalDateTime date) {
        double total = 0;

        for (Session s : sessions) {
            if (s.getDateTime().toLocalDate().equals(date.toLocalDate())) {
                total += s.getTotalRevenue();
            }
        }

        return total;
    }




//    private LocalDateTime findEarliestAvailableTime(Hall hall, Movie movie, LocalDateTime desiredTime) {
//        LocalDateTime earliest = desiredTime;
//
//        for (Session s : sessions) {
//            if (s.getHall().getHallNo() == hall.getHallNo()) {
//                LocalDateTime existingStart = s.getDateTime();
//                LocalDateTime existingEnd = existingStart.plusMinutes(s.getMovie().getDuration() + BREAK_MINUTES + EMPTY_HALL_MINUTES);
//
//                if (!earliest.isAfter(existingEnd) && !earliest.isBefore(existingStart)) {
//                    earliest = existingEnd;
//                }
//            }
//        }
//
//        return earliest.isBefore(desiredTime) ? desiredTime : earliest;
//    }
//
//    public void printTodaysSessions() {
//        LocalDateTime now = LocalDateTime.now();
//        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm");
//
//        sessions.sort(Comparator.comparing(Session::getDateTime));
//
//        System.out.println("------ Bugünün Seansları (" + now.toLocalDate() + ") ------");
//        boolean found = false;
//        for (Session s : sessions) {
//            if (s.getDateTime().toLocalDate().equals(now.toLocalDate())) {
//                System.out.println(s.getDateTime().format(timeFormat)
//                        + " | Film: " + s.getMovie().getMovieName()
//                        + " | Salon: " + s.getHall().getHallNo()
//                        + " | Koltuk Fiyatı: " + s.getBasePrice() + " TL");
//                found = true;
//            }
//        }
//        if (!found) System.out.println("Seans yok");
//    }
//
//    public void printWeeklySessions() {
//        LocalDateTime today = LocalDateTime.now();
//        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm");
//
//        sessions.sort(Comparator.comparing(Session::getDateTime));
//
//        System.out.println("------ Bu Hafta Seansları (" + today.toLocalDate() + " - " + today.plusDays(6).toLocalDate() + ") ------");
//
//        for (int i = 0; i < 7; i++) {
//            LocalDateTime day = today.plusDays(i);
//            System.out.print(day.getDayOfWeek() + ": ");
//
//            boolean hasSession = false;
//            for (Session s : sessions) {
//                if (s.getDateTime().toLocalDate().equals(day.toLocalDate())) {
//                    System.out.print(s.getDateTime().format(timeFormat)
//                            + " " + s.getMovie().getMovieName()
//                            + " (Salon " + s.getHall().getHallNo() + "), ");
//                    hasSession = true;
//                }
//            }
//
//            if (!hasSession) System.out.print("Seans yok");
//            System.out.println();
//        }
//    }
}
