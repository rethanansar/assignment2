// Demonstrates polymorphism, composition, and interface usage

public class Main {
    public static void main(String[] args) {

        // Human objects for composition
        Human studentHuman = new Human(20, "Not Ansar", true) {
            @Override
            public void activity() {}
        };
        Human employeeHuman = new Human(30, "Ansar", true) {
            @Override
            public void activity() {}
        };

        // Creating Student and Employee objects
        Student student = new Student(studentHuman, "AITU", 3.6);
        Employee employee = new Employee(employeeHuman, "Developer", 400000);

        // Polymorphism examples
        Human humanRef = employee;       // Human reference
        IWork workerRef = employee;      // IWork reference
        IStudy studyRef = student;       // IStudy reference
        Student studentRef = student;    // Class reference

        // Using all methods
        studentRef.introduce();
        studentRef.activity();
        studentRef.study();
        studentRef.takeExam();
        studentRef.showUniversity();

        System.out.println();

        humanRef.introduce();
        humanRef.activity();

        System.out.println();

        workerRef.work();
        workerRef.getSalary();

        System.out.println();

        studyRef.study();
        studyRef.takeExam();
    }
}
