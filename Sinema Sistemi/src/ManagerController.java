import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ManagerController {

    private MovieManager movieManager;
    private HallManager hallManager;
    private SessionManager sessionManager;
    private EmployeeManager employeeManager;
    private AuthService authService;

    public ManagerController(MovieManager movieManager,
                             HallManager hallManager,
                             SessionManager sessionManager,
                             EmployeeManager employeeManager,
                             AuthService authService) {

        this.movieManager = movieManager;
        this.hallManager = hallManager;
        this.sessionManager = sessionManager;
        this.employeeManager = employeeManager;
        this.authService = authService;
    }

    public void handle(int choice, Scanner scanner) {

        switch (choice) {

            // ================= FILM =================

            case 1:
                System.out.print("Film Adı: ");
                String name = scanner.nextLine();

                int id = InputHelper.getInt(scanner, "Film ID: ");
                int duration = InputHelper.getInt(scanner, "Süre (dk): ");
                int minAge = InputHelper.getInt(scanner, "Minimum yaş: ");

                System.out.println("Tür (0-ACTION 1-COMEDY 2-HORROR): ");
                int typeChoice = InputHelper.getInt(scanner, "Seçim: ");

                Type type = Type.values()[typeChoice];

                Movie movie = new Movie(name, id, duration, type, minAge);

                if (movieManager.addMovie(movie))
                    System.out.println("Film eklendi.");
                else
                    System.out.println("Bu ID zaten var.");

                break;

            case 2:
                movieManager.print();
                break;

            // ================= SALON =================

            case 3:
                int hallNo = InputHelper.getInt(scanner, "Salon No: ");
                System.out.print("Salon Adı: ");
                String hallName = scanner.nextLine();
                int seatCount = InputHelper.getInt(scanner, "Koltuk sayısı: ");
                int premiumStart = InputHelper.getInt(scanner, "Premium başlangıç: ");
                int premiumEnd = InputHelper.getInt(scanner, "Premium bitiş: ");

                Hall hall = new Hall(hallNo, hallName, seatCount, premiumStart, premiumEnd);

                if (hallManager.addHall(hall))
                    System.out.println("Salon eklendi.");
                else
                    System.out.println("Bu salon numarası zaten var.");

                break;

            case 4:
                for (Hall h : hallManager.getHalls()) {
                    System.out.println(h);
                }
                break;

            // ================= SEANS =================

            case 5:
                int movieId = InputHelper.getInt(scanner, "Film ID: ");
                Movie selectedMovie = movieManager.search(movieId);

                if (selectedMovie == null) {
                    System.out.println("Film bulunamadı.");
                    break;
                }

                int sHallNo = InputHelper.getInt(scanner, "Salon No: ");
                Hall selectedHall = hallManager.getHallByNumber(sHallNo);

                if (selectedHall == null) {
                    System.out.println("Salon bulunamadı.");
                    break;
                }

                System.out.println("Tarih (yyyy-MM-ddTHH:mm) örn: 2026-02-20T18:00");
                String dateStr = scanner.nextLine();

                LocalDateTime dateTime;
                try {
                    dateTime = LocalDateTime.parse(dateStr);
                } catch (Exception e) {
                    System.out.println("Tarih formatı hatalı.");
                    break;
                }

                double price = InputHelper.getDouble(scanner, "Base fiyat: ");

                Session session = new Session(selectedMovie, selectedHall, dateTime, price);

                if (sessionManager.addSession(session))
                    System.out.println("Seans eklendi.");
                else
                    System.out.println("Çakışma var! Seans eklenemedi.");

                break;

            case 6:
                int removeMovieId = InputHelper.getInt(scanner, "Film ID: ");
                System.out.println("Tarih (yyyy-MM-ddTHH:mm)");
                String removeDate = scanner.nextLine();

                try {
                    LocalDateTime removeDT = LocalDateTime.parse(removeDate);

                    if (sessionManager.removeSession(removeMovieId, removeDT))
                        System.out.println("Seans silindi.");
                    else
                        System.out.println("Seans bulunamadı.");

                } catch (Exception e) {
                    System.out.println("Tarih hatalı.");
                }

                break;

            // ================= EMPLOYEE =================

            case 7:
                System.out.print("Ad: ");
                String eName = scanner.nextLine();
                System.out.print("Soyad: ");
                String eSurname = scanner.nextLine();
                System.out.print("Username: ");
                String username = scanner.nextLine();
                System.out.print("Password: ");
                String password = scanner.nextLine();

                Employee employee = new Employee(eName, eSurname, username, password);

                employeeManager.addEmployee(eName, eSurname, username, password);
                authService.addUser(employee);

                System.out.println("Employee eklendi.");

                break;

            case 8:
                System.out.print("Silinecek username: ");
                String removeUsername = scanner.nextLine();

                employeeManager.removeEmployee(removeUsername);
                break;

            // ================= RAPOR =================

            case 9:
                LocalDateTime now = LocalDateTime.now();
                double revenue = sessionManager.getDailyRevenue(now);
                System.out.println("Bugünkü toplam gelir: " + revenue + " TL");
                break;

            default:
                System.out.println("Geçersiz seçim.");
        }
    }
}
