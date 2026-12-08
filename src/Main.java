import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        while (n <= 0) {
            System.out.print("Enter a positive number: ");
            n = sc.nextInt();
        }

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            int id;

            while (true) {

                System.out.print("Enter ID: ");
                id = sc.nextInt();

                if (findStudent(students, id) == null) {
                    break;
                }

                System.out.println("ID already exists! Try again.");
            }

            sc.nextLine();

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            double math;
            double science;

            do {
                System.out.print("Enter math grade: ");
                math = sc.nextDouble();

                if (math < 0 || math > 100) {
                    System.out.println("Grade must be between 0 and 100.");
                }

            } while (math < 0 || math > 100);

            do {
                System.out.print("Enter science grade: ");
                science = sc.nextDouble();

                if (science < 0 || science > 100) {
                    System.out.println("Grade must be between 0 and 100.");
                }

            } while (science < 0 || science > 100);

            students[i] = new Student(id, name, math, science);
        }

        int choice;

        do {

            showMenu();

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    showAllStudents(students);
                    break;

                case 2:
                    findById(students);
                    break;

                case 3:
                    changeGrades(students);
                    break;

                case 4:
                    showTopStudent(students);
                    break;

                case 5:
                    showPassed(students);
                    break;

                case 6:
                    showResults(students);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Wrong choice. Try again.");
            }

        } while (choice != 0);

        sc.close();
    }

    public static void showMenu() {

        System.out.println("\n===== Student Grade Manager =====");
        System.out.println("1. Display all students");
        System.out.println("2. Search by ID");
        System.out.println("3. Update grades");
        System.out.println("4. Highest average");
        System.out.println("5. Display passed students");
        System.out.println("6. Pass/Fail totals");
        System.out.println("0. Exit");
    }

    public static Student findStudent(Student[] students, int id) {

        for (int i = 0; i < students.length; i++) {

            if (students[i] != null) {

                if (students[i].getId() == id) {
                    return students[i];
                }
            }
        }

        return null;
    }

    public static void showAllStudents(Student[] students) {

        System.out.println("Number of students: " + Student.getStudentCount());

        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }

    public static void findById(Student[] students) {

        System.out.print("Enter student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(students, id);

        if (s != null) {
            s.displayInfo();
        } else {
            System.out.println("Student not found.");
        }
    }

    public static void changeGrades(Student[] students) {

        System.out.print("Enter student ID: ");
        int id = sc.nextInt();

        Student s = findStudent(students, id);

        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        double math;
        double science;

        do {
            System.out.print("Enter new math grade: ");
            math = sc.nextDouble();

            if (math < 0 || math > 100) {
                System.out.println("Invalid grade! Enter 0 to 100.");
            }

        } while (math < 0 || math > 100);

        do {
            System.out.print("Enter new science grade: ");
            science = sc.nextDouble();

            if (science < 0 || science > 100) {
                System.out.println("Invalid grade! Enter 0 to 100.");
            }

        } while (science < 0 || science > 100);

        s.setMathGrade(math);
        s.setScienceGrade(science);

        System.out.println("Grades updated successfully.");
    }

    public static void showTopStudent(Student[] students) {

        Student highest = students[0];

        for (int i = 1; i < students.length; i++) {

            if (students[i].getAverage() > highest.getAverage()) {
                highest = students[i];
            }
        }

        System.out.println("Student with highest average:");
        highest.displayInfo();
    }

    public static void showPassed(Student[] students) {

        boolean found = false;

        for (int i = 0; i < students.length; i++) {

            if (students[i].getAverage() >= 60) {
                students[i].displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students passed.");
        }
    }

    public static void showResults(Student[] students) {

        int pass = 0;
        int fail = 0;

        for (int i = 0; i < students.length; i++) {

            if (students[i].getStatus().equals("Pass")) {
                pass++;
            } else {
                fail++;
            }
        }

        System.out.println("Passed students: " + pass);
        System.out.println("Failed students: " + fail);
    }
}
