import java.util.ArrayList;
import java.util.List;

public class HallManager {

    private List<Hall> halls;

    public HallManager() {
        this.halls = new ArrayList<>();
    }

    // Salon ekle
    public boolean addHall(Hall hall) {
        // Aynı salon numarası kontrolü
        if (getHallByNumber(hall.getHallNo()) != null) {
            return false;
        }
        halls.add(hall);
        return true;
    }

    // Salon numarasına göre bul
    public Hall getHallByNumber(int hallNo) {
        for (Hall h : halls) {
            if (h.getHallNo() == hallNo)
                return h;
        }
        return null;
    }

    // Tüm salonları listele
//    public void printAllHalls() {
//        if (halls.isEmpty()) {
//            System.out.println("Henüz salon eklenmedi!");
//            return;
//        }
//        System.out.println("------ Salonlar ------");
//        for (Hall h : halls) {
//            System.out.println(h);
//        }
//    }

    // Tüm salonları getir (çoklu seans ekleme gibi işlemler için)
    public List<Hall> getHalls() {
        return halls;
    }
}
