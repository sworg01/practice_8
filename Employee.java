import java.util.Objects;

// Імутабельний клас: усі поля final, тому його безпечно зберігати у HashSet
public class Employee {
    private final String name;
    private final String surname;
    private final double salary;

    public Employee(String name, String surname, double salary) {
        this.name = name;
        this.surname = surname;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public double getSalary() {
        return salary;
    }

    // equals() та hashCode() перевизначені узгоджено (за тими самими полями),
    // інакше HashSet порівнював би об'єкти за посиланнями і пропускав дублікати.
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee other = (Employee) o;
        return Double.compare(salary, other.salary) == 0
                && Objects.equals(name, other.name)
                && Objects.equals(surname, other.surname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, salary);
    }

    @Override
    public String toString() {
        return name + " " + surname + " (" + salary + ")";
    }
}
