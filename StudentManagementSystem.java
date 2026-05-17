import java.util.*;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);

        if (marks >= 35) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }
 System.out.println();
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Rahul", 78);
        Student s2 = new Student(102, "Aman", 32);
        Student s3 = new Student(103, "Priya", 91);

        System.out.println("STUDENT MANAGEMENT SYSTEM");
        System.out.println();

        s1.display();
        s2.display();
        s3.display();
    }
}
