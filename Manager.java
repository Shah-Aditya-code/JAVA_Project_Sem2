

class Manager extends Employee implements Bonus {
    private double bonus;

    public Manager(int id, String name, double salary, double bonus) {
        super(id, name, salary);
        this.bonus = bonus;
    }

    @Override
    public double calculateBonus() {
        return bonus;
    }

    @Override
    public double calculateSalary() {
        return salary + bonus;
    }
}
