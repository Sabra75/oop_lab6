package lab6;

public class Student extends Employee {

    public Student(String name, int age, int studentId) {
        super(name, age, studentId, "Student", 0);
        setBonus(0);
    }

    @Override
    public void setBasicSalary(double basicSalary) {
        System.out.println("[Warning] Students have no salary!");
    }

    @Override
    public void setBonus(double bonus) {
        System.out.println("[Warning] Students have no bonus!");
    }

    @Override
    public double calculateTotalSalary() {
        return 0;
    }

    @Override
    public void displayDetails() {
        System.out.println("Student ID: " + getEmployeeId() +
                ", Name: " + getName() +
                ", Age: " + getAge() +
                ", Role: Student (No Salary)");
    }

    @Override
    public String toString() {
        return "Student [ID=" + getEmployeeId() +
                ", Name=" + getName() +
                ", Age=" + getAge() + "]";
    }
}