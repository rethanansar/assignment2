// Implements both IStudy and IWork

public class Employee implements IStudy, IWork {

    private Human humanData;  // composition
    private String position;
    private double salary;

    public Employee(Human humanData, String position, double salary) {
        this.humanData = humanData;
        this.position = position;
        this.salary = salary;
    }

    // Implementation of abstract method
    public void activity() {
        System.out.println("Employee is performing tasks");
    }

    // IWork methods
    @Override
    public void work() {
        System.out.println("Employee is working as " + position);
    }

    @Override
    public void getSalary() {
        System.out.println("Salary: " + salary);
    }

    // IStudy methods
    @Override
    public void study() {
        System.out.println("Employee is learning new skills");
    }

    @Override
    public void takeExam() {
        System.out.println("Employee passed certification exam");
    }

    public void introduce() {
        humanData.introduce();
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalaryValue() {
        return salary;
    }
}
