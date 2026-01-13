package demo;

// Immutable class
final class Student {
    private final String name;
    private final int age;

    // Constructor to initialize fields
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters only (no setters)
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Optional: Display info
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class ImmutableDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Chandu", 22);
        s1.displayInfo();

    }
}
