public class Manager extends Person {

    public Manager(String name, String surname, String username, String password) {
        super(name, surname, username, password);
    }

    @Override
    public void showMenu() {

        System.out.println("\n=== MANAGER PANEL ===");
        System.out.println("1- Film Ekle");
        System.out.println("2- Film Listele");
        System.out.println("3- Salon Ekle");
        System.out.println("4- Salon Listele");
        System.out.println("5- Seans Oluştur");
        System.out.println("6- Seans Sil");
        System.out.println("7- Employee Ekle");
        System.out.println("8- Employee Sil");
        System.out.println("9- Günlük Gelir Raporu");
        System.out.println("0- Çıkış");
    }
}
