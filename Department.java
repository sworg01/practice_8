import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Department {
    private final String name;
    private final Employee head;
    // Множина замість списку: один і той самий працівник не може бути доданий двічі
    private final Set<Employee> employees = new HashSet<Employee>();

    public Department(String name, Employee head) {
        this.name = name;
        this.head = head;
    }

    // Повертає false, якщо такий працівник уже є у відділі
    public boolean addEmployee(Employee employee) {
        return employees.add(employee);
    }

    public String getName() {
        return name;
    }

    public Employee getHead() {
        return head;
    }

    public Set<Employee> getEmployees() {
        return employees;
    }

    // equals() та hashCode() враховують лише незмінні поля (name, head).
    // Множину працівників не враховуємо: вона змінюється, і тоді відділ
    // «загубився» б у HashSet фірми після додавання нового працівника.
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Department other = (Department) o;
        return Objects.equals(name, other.name) && Objects.equals(head, other.head);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, head);
    }

    @Override
    public String toString() {
        return name;
    }
}
