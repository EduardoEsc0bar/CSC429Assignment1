import java.util.Objects;

/**
 *
 * @author eduardoescobar
 */
public class Employee {
    private int id;
    private String name;
    private int salary;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    /* Include member variables for id(int), name(String), salary(int)
1. Member variables: id(int), name(String), salary(int)
2. Write get/set methods and constructors as necessary.
3. Implement an equals override. It should return true if the id values are equal and values
otherwise (only base the test on the id). */

}
