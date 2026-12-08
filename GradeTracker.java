
public class GradeTracker {

    public static void main(String[] args) {

        Student student1 = new Student(
            "Faiz", "24p3065",
            new double[]{85, 90, 80}
        );

        Student student2 = new Student(
            "Maaz", "24p3002",
            new double[]{75, 80, 85}
        );

        Student student3 = new Student(
            "Muzammil", "24p3003",
            new double[]{90, 95, 88}
        );

        System.out.println("Student Grade Tracker");

        System.out.println(student1.name + " - Average: " + student1.average());
        System.out.println(student2.name + " - Average: " + student2.average());
        System.out.println(student3.name + " - Average: " + student3.average());
    }
}
