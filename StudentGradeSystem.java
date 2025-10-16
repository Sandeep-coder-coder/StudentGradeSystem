import java.util.*;

class Student {
    String name;
    int[] marks;
    double average;
    char grade;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
        calculateAverageAndGrade();
    }

    void calculateAverageAndGrade() {
        int sum = 0;
        for (int m : marks) sum += m;
        average = sum / (double) marks.length;

        if (average >= 90) grade = 'A';
        else if (average >= 75) grade = 'B';
        else if (average >= 50) grade = 'C';
        else grade = 'F';
    }

    void display() {
        System.out.printf("%-10s  %-10.2f  %-5c\n", name, average, grade);
    }
}

public class StudentGradeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add Student\n2. View Students\n3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter student name: ");
                    sc.nextLine(); // clear buffer
                    String name = sc.nextLine();
                    int[] marks = new int[3];
                    for (int i = 0; i < 3; i++) {
                        System.out.print("Enter mark " + (i + 1) + ": ");
                        marks[i] = sc.nextInt();
                    }
                    students.add(new Student(name, marks));
                }
                case 2 -> {
                    if (students.isEmpty())
                        System.out.println("No students added yet!");
                    else {
                        System.out.printf("%-10s  %-10s  %-5s\n", "Name", "Average", "Grade");
                        for (Student s : students) s.display();
                    }
                }
                case 3 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
