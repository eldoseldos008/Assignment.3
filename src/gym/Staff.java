package gym;

public class Staff {

    protected String name;
    protected double salary;

    public Staff(String name, double salary) {
        setName(name);
        setSalary(salary);
    }

    public void setName(String name) {
        if (!name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Name cannot be empty");
        }
    }

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary must be positive");
        }
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void work() {
        System.out.println("Staff is working");
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Salary: " + salary;
    }
}

