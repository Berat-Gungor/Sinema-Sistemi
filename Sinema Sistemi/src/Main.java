import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ================= MANAGERLAR =================
        MovieManager movieManager = new MovieManager();
        HallManager hallManager = new HallManager();
        SessionManager sessionManager = new SessionManager();
        EmployeeManager employeeManager = new EmployeeManager();
        AuthService authService = new AuthService();

        // Default Admin
        Manager admin = new Manager("Admin", "Admin", "admin", "1234");
        authService.addUser(admin);

        // ================= CONTROLLERS =================
        ManagerController managerController =
                new ManagerController(movieManager, hallManager,
                        sessionManager, employeeManager, authService);

        EmployeeController employeeController =
                new EmployeeController(sessionManager);

        // ================= LOGIN LOOP =================
        while (true) {

            System.out.println("\n==== CINEMA AUTOMATION LOGIN ====");
            System.out.print("Username: ");
            String username = scanner.nextLine();

            System.out.print("Password: ");
            String password = scanner.nextLine();

            Person user = authService.login(username, password);

            if (user == null) {
                System.out.println("Hatalı giriş!");
                continue;
            }

            System.out.println("Hoşgeldiniz " + user.getUsername());

            // ================= MENU LOOP =================
            while (true) {

                user.showMenu();
                int choice = InputHelper.getInt(scanner, "Seçim: ");

                if (choice == 0) {
                    System.out.println("Çıkış yapıldı.");
                    break;
                }

                if (user instanceof Manager) {
                    managerController.handle(choice, scanner);
                }
                else if (user instanceof Employee) {
                    employeeController.handle(choice, scanner);
                }
            }
        }
    }
}
