package PRACTICE.TCS.training;

import java.util.*;

public class studentGradeTracker {
    public static void main(String args[]) throws Exception {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> studentList = new ArrayList<>();
        boolean flag = true;

        // Input student data
        while (flag) {
            try {
                long studentId = sc.nextLong(); // Reading long value
                sc.nextLine(); // Consuming newline after number input
                String studentName = sc.nextLine(); // Reading string
                int grade = sc.nextInt(); // Reading integer
                sc.nextLine(); // Consuming newline after number input
                studentList.add(new Student(studentId, studentName, grade));

                System.out.println("Do you want to continue? Enter 'n' to stop or anything else to continue.");
                String next = sc.nextLine();
                if (next.equalsIgnoreCase("n")) {
                    flag = false;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter the correct data type.");
                sc.nextLine(); // Consume the invalid input and proceed
            }
        }

        // Additional logic to handle updates and display students...
    }
}

class Student {
    long studentId;
    String studentName;
    ArrayList<Integer> grades = new ArrayList<>();

    public Student(long studentId, String studentName, int initialGrade) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.grades.add(initialGrade);
    }

    // Getters and additional methods here...
}
