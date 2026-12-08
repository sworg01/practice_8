import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

// Задача 4 (додаткова функціональність з Map):
//  1) фонд заробітної плати кожного відділу — HashMap<Department, Double>;
//  2) довідник співробітників за прізвищем — TreeMap<String, Employee>
//     (ключі автоматично відсортовані за алфавітом, пошук за прізвищем O(log n)).
public class Task4 { 

    // Сума зарплат начальника та працівників кожного відділу
    public static Map<Department, Double> getSalaryFund(Firm firm) {
        Map<Department, Double> fund = new HashMap<Department, Double>();
        for (Department department : firm.getDepartments()) {
            double sum = department.getHead().getSalary();
            for (Employee employee : department.getEmployees()) {
                sum += employee.getSalary();
            }
            fund.put(department, sum);
        }
        return fund;
    }

    // Довідник «прізвище -> співробітник», впорядкований за прізвищем
    public static Map<String, Employee> getEmployeesBySurname(Firm firm) {
        Map<String, Employee> book = new TreeMap<String, Employee>();
        Set<Employee> all = Task3.getAllEmployees(firm);
        for (Employee employee : all) {
            book.put(employee.getSurname(), employee);
        }
        return book;
    }

    public static void main(String[] args) {
        Firm firm = Firm.createSample();

        System.out.println("Фонд заробітної плати відділів:");
        Map<Department, Double> fund = getSalaryFund(firm);
        for (Map.Entry<Department, Double> entry : fund.entrySet()) {
            System.out.println("  " + entry.getKey().getName() + ": " + entry.getValue());
        }

        System.out.println("Довідник співробітників (за прізвищем):");
        Map<String, Employee> book = getEmployeesBySurname(firm);
        for (Map.Entry<String, Employee> entry : book.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        String surname = "Ткач";
        Employee found = book.get(surname);
        System.out.println("Пошук за прізвищем \"" + surname + "\": "
                + (found != null ? found : "не знайдено"));
    }
}
