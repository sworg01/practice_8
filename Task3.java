import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

// Задача 3: множина усіх співробітників фірми (з начальниками та директором).
// Спосіб перегляду: b) типізований ітератор.
public class Task3 {

    public static Set<Employee> getAllEmployees(Firm firm) {
        Set<Employee> result = new HashSet<Employee>();
        result.add(firm.getDirector());

        Iterator<Department> depIt = firm.getDepartments().iterator();
        while (depIt.hasNext()) {
            Department department = depIt.next();
            result.add(department.getHead());

            Iterator<Employee> empIt = department.getEmployees().iterator();
            while (empIt.hasNext()) {
                result.add(empIt.next());
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Firm firm = Firm.createSample();
        Set<Employee> all = getAllEmployees(firm);
        System.out.println("Усі співробітники фірми (" + all.size() + "):");
        for (Employee e : all) {
            System.out.println("  " + e);
        }

        // Демонстрація роботи equals()/hashCode(): рівний об'єкт знаходиться у множині
        Employee copy = new Employee("Андрій", "Бондар", 5500);
        System.out.println("Містить " + copy + ": " + all.contains(copy));
        System.out.println("Повторне додавання директора: " + all.add(firm.getDirector()));
    }
}
