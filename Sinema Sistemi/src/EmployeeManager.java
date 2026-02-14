import java.util.ArrayList;

public class EmployeeManager {

    private ArrayList<Employee> employees = new ArrayList<>();


    public void addEmployee(String name, String surname, String username, String password) {

        // aynı username var mı kontrol
        for (Employee e : employees) {
            if (e.getUsername().equals(username)) {
                System.out.println("Bu username zaten kullanılıyor!");
                return;
            }
        }

        employees.add(new Employee(name, surname, username, password));
        System.out.println("Employee başarıyla eklendi.");
    }

    // Employee silme
    public void removeEmployee(String username) {

        Employee toRemove = null;

        for (Employee e : employees) {
            if (e.getUsername().equals(username)) {
                toRemove = e;
                break;
            }
        }

        if (toRemove != null) {
            employees.remove(toRemove);
            System.out.println("Employee silindi.");
        } else {
            System.out.println("Employee bulunamadı.");
        }
    }

    // Listeleme
    public void listEmployees() {

        if (employees.isEmpty()) {
            System.out.println("Hiç employee yok.");
            return;
        }

        for (Employee e : employees) {
            System.out.println(e.getUsername());
        }
    }

    // Arama (login için kullanabilirsin)
    public Employee findEmployee(String username) {

        for (Employee e : employees) {
            if (e.getUsername().equals(username)) {
                return e;
            }
        }

        return null;
    }

    // Listeyi dışarı vermek istersen (isteğe bağlı)
    public ArrayList<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }
}
