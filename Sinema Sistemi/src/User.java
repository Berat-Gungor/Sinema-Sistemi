public class User {
    private String name;
    private String surname;
    private int age;
    private int ticketNo; // biz koltuk numarasına göre veriyoruz

    public User(String name, String surname, int age, int ticketNo){
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.ticketNo = ticketNo;
    }

    public String getName() { return name; }
    public String getSurname() { return surname; }
    public int getAge() { return age; }
    public int getTicketNo() { return ticketNo; }

    @Override
    public String toString() {
        return "İsim: " + name + " Soyad: " + surname + " Yaş: " + age + " Bilet Numarası: " + ticketNo;
    }
}
