class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class MemoryTraceDemo {

    public static void main(String[] args) {

        // Creating three objects
        Student s1 = new Student(101, "Asha");
        Student s2 = new Student(102, "Ravi");
        Student s3 = new Student(103, "Priya");

        System.out.println("Student Object Details:");

        System.out.println("\nObject 1:");
        s1.display();

        System.out.println("\nObject 2:");
        s2.display();

        System.out.println("\nObject 3:");
        s3.display();

        System.out.println("\nUpdating Student 2:");
        updateName(s2);

        System.out.println("\nAfter Updating:");
        s2.display();

        System.out.println("\nMemory Explanation:");
        System.out.println("s1, s2 and s3 are references in the stack.");
        System.out.println("Three Student objects are stored in the heap.");
    }

    static void updateName(Student student) {
        student.name = "Rahul";
    }
}

