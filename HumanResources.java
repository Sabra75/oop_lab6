package lab6;

public final class HumanResources {
    private static final int MAX_PERSONS = 6;
    private Person[] persons;
    private int count;

    public HumanResources() {
        persons = new Person[MAX_PERSONS];
        count = 0;
    }

    protected static void logAction(String action) {
        System.out.println("[LOG] " + action);
    }

    protected boolean isPersonExists(int id) {
        for (int i = 0; i < count; i++) {
            if (persons[i] instanceof Employee) {
                Employee emp = (Employee) persons[i];
                if (emp.getEmployeeId() == id) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean addPerson(Person person) {
        if (count >= MAX_PERSONS) {
            logAction("Cannot add person. Capacity reached!");
            return false;
        }
        if (person == null) {
            logAction("Cannot add null person.");
            return false;
        }

        if (person instanceof Employee) {
            Employee emp = (Employee) person;
            if (isPersonExists(emp.getEmployeeId())) {
                logAction("ID " + emp.getEmployeeId() + " already exists.");
                return false;
            }
        }

        persons[count] = person;
        count++;
        logAction("Added: " + person.getClass().getSimpleName() + " - " + person.getName());
        return true;
    }

    public boolean updateBonus(int employeeId, double bonus) {
        for (int i = 0; i < count; i++) {
            if (persons[i] instanceof Employee && !(persons[i] instanceof Student)) {
                Employee emp = (Employee) persons[i];
                if (emp.getEmployeeId() == employeeId) {
                    emp.setBonus(bonus);
                    logAction("Bonus updated for Employee ID: " + employeeId);
                    return true;
                }
            }
        }
        logAction("Employee ID " + employeeId + " not found or is a Student.");
        return false;
    }

    public void displayAllPersons() {
        if (count == 0) {
            System.out.println("No persons to display.");
            return;
        }
        System.out.println("\n--- All Persons ---");
        for (int i = 0; i < count; i++) {
            if (persons[i] instanceof Employee) {
                ((Employee) persons[i]).displayDetails();
            } else {
                System.out.println(persons[i].toString());
            }
        }
        System.out.println("--------------------\n");
    }

    public void displayStudentsOnly() {
        System.out.println("\n--- Students List ---");
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (persons[i] instanceof Student) {
                ((Student) persons[i]).displayDetails();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No students found.");
        }
        System.out.println("---------------------\n");
    }

    public void displayEmployeesOnly() {
        System.out.println("\n--- Employees List ---");
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (persons[i] instanceof Employee && !(persons[i] instanceof Student)) {
                ((Employee) persons[i]).displayDetails();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found.");
        }
        System.out.println("----------------------\n");
    }
}