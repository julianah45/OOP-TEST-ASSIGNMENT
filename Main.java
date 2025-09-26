// Main.java

// Abstract class (Abstraction)
abstract class Person {
    String name;
    int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Normal method
    void introduce() {
        System.out.println("Hello, my name is " + name + " and I am " + age + " years old.");
    }

    // Abstract method (must be implemented by subclasses)
    abstract void role();
}

// Child class (Inheritance)
class Student extends Person {
    String course;

    // Constructor
    Student(String name, int age, String course) {
        super(name, age);
        this.course = course;
    }

    @Override
    void role() {
        System.out.println(name + " is a student studying " + course + ".");
    }

    void study() {
        System.out.println(name + " is studying hard!");
    }
}

// Another child class
class Teacher extends Person {
    String subject;

    // Constructor
    Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    @Override
    void role() {
        System.out.println(name + " is a teacher of " + subject + ".");
    }

    void teach() {
        System.out.println(name + " is teaching " + subject + " to students.");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // Create objects
        Student student1 = new Student("Alice", 20, "Computer Science");
        Teacher teacher1 = new Teacher("Mr. John", 40, "Mathematics");

        // Call methods
        student1.introduce();
        student1.role();
        student1.study();

        System.out.println("-------------------");

        teacher1.introduce();
        teacher1.role();
        teacher1.teach();
    }
}
