import java.util.*;

/** CRUD operations backed by List, Set and Map collections. */
public class EmployeeManager {
    private final List<Employee> employees = new ArrayList<>();
    private final Set<Integer> employeeIds = new HashSet<>();
    private final Map<Integer, Employee> employeesById = new HashMap<>();

    public boolean addEmployee(Employee employee) {
        if (employee == null || !employeeIds.add(employee.getId())) return false;
        employees.add(employee);
        employeesById.put(employee.getId(), employee);
        return true;
    }

    public boolean updateEmployee(int id, String name, String department, double salary) {
        Employee employee = employeesById.get(id);
        if (employee == null) return false;
        employee.setName(name);
        employee.setDepartment(department);
        employee.setSalary(salary);
        return true;
    }

    public boolean deleteEmployee(int id) {
        Employee employee = employeesById.remove(id);
        if (employee == null) return false;
        employees.remove(employee);
        employeeIds.remove(id);
        return true;
    }

    public Employee findEmployee(int id) { return employeesById.get(id); }
    public List<Employee> getAllEmployees() { return new ArrayList<>(employees); }
    public int getEmployeeCount() { return employees.size(); }
}
