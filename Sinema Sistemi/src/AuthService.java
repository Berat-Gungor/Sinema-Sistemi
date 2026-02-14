import java.util.ArrayList;
import java.util.List;

public class AuthService {

    private List<Person> users;

    public AuthService() {
        users = new ArrayList<>();
    }

    // Sisteme kullanıcı ekleme
    public void addUser(Person person) {
        users.add(person);
    }

    // Login işlemi
    public Person login(String username, String password) {

        for (Person p : users) {
            if (p.getUsername().equals(username)
                    && p.checkPassword(password)) {
                return p;
            }
        }

        return null; // yanlış giriş
    }

    public List<Person> getUsers() {
        return users;
    }
}
