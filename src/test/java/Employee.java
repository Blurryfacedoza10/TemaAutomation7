public class Employee {

    String name;
    double salary;
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    public void increaseSalary(double percent) {
        if (percent > 0) {
            salary += salary * (percent / 100);
            System.out.println("Salariul lui " + name + " a crescut cu " + percent + "%.");
        }
    }
    public double getSalary() {
        return salary;
    }
    public static void main(String[] args) {

        Employee angajat1 = new Employee("Andrei", 5000);
        Employee angajat2 = new Employee("Maria", 6000);
        System.out.println("Salariu inițial " + angajat1.name + ": " + angajat1.getSalary());
        System.out.println("Salariu inițial " + angajat2.name + ": " + angajat2.getSalary() + "\n");
        angajat1.increaseSalary(15);
        System.out.println("Salariu final " + angajat1.name + ": " + angajat1.getSalary());
        System.out.println("Salariu final " + angajat2.name + ": " + angajat2.getSalary());
    }
}