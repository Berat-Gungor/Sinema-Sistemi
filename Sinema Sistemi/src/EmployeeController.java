import java.util.List;
import java.util.Scanner;

public class EmployeeController {

    private SessionManager sessionManager;

    public EmployeeController(SessionManager sessionManager) {
        this.sessionManager = sessionManager;
    }

    public void handle(int choice, Scanner scanner) {

        switch (choice) {

            // ================= SEANS LİSTELE =================
            case 1:

                List<Session> sessions = sessionManager.getSessions();

                if (sessions.isEmpty()) {
                    System.out.println("Seans bulunmuyor.");
                    break;
                }

                for (int i = 0; i < sessions.size(); i++) {
                    System.out.println(i + " - " + sessions.get(i));
                }

                break;

            // ================= KOLTUK SAT =================
            case 2:

                List<Session> sellSessions = sessionManager.getSessions();

                if (sellSessions.isEmpty()) {
                    System.out.println("Seans yok.");
                    break;
                }

                // Seansları listele
                for (int i = 0; i < sellSessions.size(); i++) {
                    System.out.println(i + " - " + sellSessions.get(i));
                }

                int sessionIndex = InputHelper.getInt(scanner, "Seans seç: ");

                if (sessionIndex < 0 || sessionIndex >= sellSessions.size()) {
                    System.out.println("Geçersiz seans.");
                    break;
                }

                Session selectedSession = sellSessions.get(sessionIndex);

                // 🔽 BOŞ KOLTUKLARI GÖSTER
                System.out.println("---- Boş Koltuklar ----");
                for (Seat s : selectedSession.getSeats()) {
                    if (!s.isOccupied()) {
                        String type = (s instanceof PremiumSeat) ? "Premium" : "Normal";
                        System.out.println("Koltuk No: " + s.getSeatNumber() + " (" + type + ")");
                    }
                }

                int seatNo = InputHelper.getInt(scanner, "Koltuk No: ");

                System.out.print("Müşteri Ad: ");
                String name = scanner.nextLine();

                System.out.print("Müşteri Soyad: ");
                String surname = scanner.nextLine();

                int age = InputHelper.getInt(scanner, "Yaş: ");

                User user = new User(name, surname, age, seatNo);

                double paid = InputHelper.getDouble(scanner, "Ödenen miktar: ");

                // 🔽 REZERVASYON VE PARA ÜSTÜ
                ReservationResult result = selectedSession.reserveSeat(seatNo, user, paid);

                switch(result) {
                    case SUCCESS:
                        double seatPrice = selectedSession.calculateSeatPrice(
                                selectedSession.getSeats().get(seatNo - 1));
                        double change = paid - seatPrice;
                        System.out.println("Bilet satıldı! Fiyat: " + seatPrice + " TL");
                        if(change > 0)
                            System.out.println("Para üstü: " + change + " TL");
                        break;
                    case INVALID_SEAT:
                        System.out.println("Geçersiz koltuk numarası!");
                        break;
                    case ALREADY_RESERVED:
                        System.out.println("Bu koltuk zaten dolu!");
                        break;
                    case INSUFFICIENT_PAYMENT:
                        System.out.println("Yetersiz ödeme! Gerekli: "
                                + selectedSession.calculateSeatPrice(
                                selectedSession.getSeats().get(seatNo - 1)) + " TL");
                        break;
                    case AGE_RESTRICTED:
                        System.out.println("Yaş sınırı nedeniyle satılamaz.");
                        break;
                }

                break;

            // ================= KOLTUK İPTAL =================
            case 3:

                List<Session> cancelSessions = sessionManager.getSessions();

                if (cancelSessions.isEmpty()) {
                    System.out.println("Seans yok.");
                    break;
                }

                for (int i = 0; i < cancelSessions.size(); i++) {
                    System.out.println(i + " - " + cancelSessions.get(i));
                }

                int cancelIndex = InputHelper.getInt(scanner, "Seans seç: ");

                if (cancelIndex < 0 || cancelIndex >= cancelSessions.size()) {
                    System.out.println("Geçersiz seans.");
                    break;
                }

                Session cancelSession = cancelSessions.get(cancelIndex);

                // 🔽 DOLU KOLTUKLARI GÖSTER
                System.out.println("---- Dolu Koltuklar ----");
                for (Seat s : cancelSession.getSeats()) {
                    if (s.isOccupied()) {
                        System.out.println("Koltuk No: " + s.getSeatNumber());
                    }
                }

                int cancelSeat = InputHelper.getInt(scanner, "Koltuk No: ");

                CancelResult cancelResult =
                        cancelSession.cancelSeat(cancelSeat);

                switch(cancelResult) {
                    case SUCCESS:
                        System.out.println("Koltuk iptal edildi.");
                        break;
                    case INVALID_SEAT:
                        System.out.println("Geçersiz koltuk numarası!");
                        break;
                    case ALREADY_EMPTY:
                        System.out.println("Bu koltuk zaten boş!");
                        break;
                }

                break;

            // ================= SEANS GELİR =================
            case 4:

                List<Session> revenueSessions = sessionManager.getSessions();

                if (revenueSessions.isEmpty()) {
                    System.out.println("Seans yok.");
                    break;
                }

                for (int i = 0; i < revenueSessions.size(); i++) {
                    System.out.println(i + " - " + revenueSessions.get(i));
                }

                int revenueIndex = InputHelper.getInt(scanner, "Seans seç: ");

                if (revenueIndex < 0 || revenueIndex >= revenueSessions.size()) {
                    System.out.println("Geçersiz seans.");
                    break;
                }

                Session revenueSession = revenueSessions.get(revenueIndex);

                System.out.println("Toplam Gelir: "
                        + revenueSession.getTotalRevenue() + " TL");

                System.out.println("Normal Koltuk Geliri: "
                        + revenueSession.getNormalRevenue() + " TL");

                System.out.println("Premium Koltuk Geliri: "
                        + revenueSession.getPremiumRevenue() + " TL");

                System.out.println("Satılan Koltuk Sayısı: "
                        + revenueSession.getSoldSeatCount());

                break;

            default:
                System.out.println("Geçersiz seçim.");
        }
    }
}
