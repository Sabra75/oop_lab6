package lab6;

public class Employee extends Person {
    private int employeeId;
    private String role;
    private double basicSalary;
    private double bonus;

    public Employee(String name, int age, int employeeId, String role, double basicSalary) {
        super(name, age);
        this.employeeId = employeeId;
        this.role = role;
        this.basicSalary = basicSalary;
        this.bonus = 0;
    }

    public Employee(String name, int age, int employeeId, String role) {
        this(name, age, employeeId, role, 5000);
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public boolean equals(Employee emp) {
        return this.employeeId == emp.getEmployeeId();
    }

    public double calculateTotalSalary() {
        return basicSalary + bonus;
    }

    public void displayDetails() {
        System.out.println("ID: " + employeeId +
                ", Name: " + getName() +
                ", Age: " + getAge() +
                ", Role: " + role +
                ", Total Salary: " + calculateTotalSalary());
    }

    @Override
    public String toString() {
        return "Employee [ID=" + employeeId +
                ", Name=" + getName() +
                ", Age=" + getAge() +
                ", Role=" + role +
                ", Salary=" + calculateTotalSalary() + "]";
    }
}