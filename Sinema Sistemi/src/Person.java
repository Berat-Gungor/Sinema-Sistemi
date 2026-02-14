public abstract class Person {

    private String name;
    private String surname;
    private String username;
    private String password;

    public Person(String name, String surname, String username, String password) {
        this.name = name;
        this.surname = surname;
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public abstract void showMenu();
}
