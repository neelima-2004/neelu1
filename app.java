class Student {
    int rollNo;
    String name;
    int marks;

    Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }
}

public class StudentTable {
    public static void main(String[] args) {
        Student[] students = {
            new Student(101, "Alice", 85),
            new Student(102, "Bob", 90),
            new Student(103, "Charlie", 78)
        };

        System.out.println("---------------------------------------");
        System.out.printf("%-10s %-15s %-10s%n", "Roll No", "Name", "Marks");
        System.out.println("---------------------------------------");

        for (Student s : students) {
            System.out.printf("%-10d %-15s %-10d%n",
                    s.rollNo, s.name, s.marks);
        }

        System.out.println("---------------------------------------");
    }
}
