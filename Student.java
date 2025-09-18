import java.util.*;

class Student {
    String name;
    String grade;
    ArrayList<String> courses = new ArrayList<>();

    Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
    }

    void addCourse(String course) {
        courses.add(course);
    }

    void removeCourse(String course) {
        courses.remove(course);
    }

    void display() {
        System.out.println("Name: " + name + ", Grade: " + grade + ", Courses: " + courses);
    }

    public static void main(String[] args) {
        Student s = new Student("Tom", "A");
        s.addCourse("Math");
        s.addCourse("Science");
        s.display();

        s.removeCourse("Math");
        s.display();
    }
}
