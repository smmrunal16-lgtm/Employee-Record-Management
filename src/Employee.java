import java.util.Objects;

/** Represents one employee record. */
public class Employee {
    private final int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        if (id <= 0) throw new IllegalArgumentException("ID must be positive.");
        this.id = id;
        setName(name);
        setDepartment(department);
        setSalary(salary);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty.");
        this.name = name.trim();
    }
    public void setDepartment(String department) {
        if (department == null || department.trim().isEmpty()) throw new IllegalArgumentException("Department cannot be empty.");
        this.department = department.trim();
    }
    public void setSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0) throw new IllegalArgumentException("Salary must be a valid non-negative number.");
        this.salary = salary;
    }

    @Override
    public String toString() {
        return String.format("ID: %-6d | Name: %-20s | Department: %-15s | Salary: %.2f",
                id, name, department, salary);
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Employee)) return false;
        return id == ((Employee) obj).id;
    }
    @Override
    public int hashCode() { return Objects.hash(id); }
}
