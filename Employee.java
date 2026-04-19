

abstract class Employee {
    protected int id;
    protected String name;
    protected double salary;

    // Constructor
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Abstract method
    public abstract double calculateSalary();

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + calculateSalary());
    }
}
