// Abstract Human class
// Holds basic human attributes (age, fullName, isAlive)
// Used in Employee and Student classes via composition

public abstract class Human {

    // Protected fields allow access in composition classes
    protected int age;
    protected String fullName;
    protected boolean isAlive;

    // Constructor to initialize all fields
    public Human(int age, String fullName, boolean isAlive) {
        this.age = age;
        this.fullName = fullName;
        this.isAlive = isAlive;
    }

    // Getter for fullName
    public String getFullName() {
        return fullName;
    }

    // Method to introduce the human
    public void introduce() {
        System.out.println("My name is " + fullName + ", age: " + age);
    }

    // Abstract method: implemented in Employee or Student
    public abstract void activity();
}
