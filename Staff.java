

class Staff extends Employee {

    // Constructor
    public Staff(int id, String name, double salary) {
        super(id, name, salary);
    }

    // Overloaded constructor
    public Staff(int id, String name) {
        super(id, name, 0.0);
    }

    @Override
    public double calculateSalary() {
        return salary;
    }
}
