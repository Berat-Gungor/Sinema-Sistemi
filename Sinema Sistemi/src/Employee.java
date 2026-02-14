public class Employee extends Person {

    public Employee(String name, String surname, String username, String password) {
        super(name, surname, username, password);
    }

    @Override
    public void showMenu() {

        System.out.println("\n=== EMPLOYEE PANEL ===");
        System.out.println("1- Seans Listele");
        System.out.println("2- Koltuk Sat");
        System.out.println("3- Koltuk İptal");
        System.out.println("4- Seans Gelir Bilgisi");
        System.out.println("0- Çıkış");
    }
}
