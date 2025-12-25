// Implements only IStudy

public final class Student implements IStudy {

    private final String universityName;  // final field
    private Human humanData;              // composition
    private double gpa;

    public Student(Human humanData, String universityName, double gpa) {
        this.humanData = humanData;
        this.universityName = universityName;
        this.gpa = gpa;
    }

    // Implementation of abstract method
    public void activity() {
        System.out.println("Student is attending classes");
    }

    // IStudy interface methods
    @Override
    public void study() {
        System.out.println("Student is studying");
    }

    @Override
    public void takeExam() {
        System.out.println("Student is taking an exam");
    }

    // Final method → cannot be overridden
    public final void showUniversity() {
        System.out.println("University: " + universityName);
    }

    // Composition-based introduce
    public void introduce() {
        humanData.introduce();
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
}
