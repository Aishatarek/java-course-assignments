import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] students = new String[5];
        int[][] grades = new int[5][3];
        for (int i = 0; i < students.length; i++) {
            System.out.println("Enter student name:");
            students[i] = input.next();
            System.out.println("grades are from 1 to 100:");

            for (int j = 0; j < grades[i].length; j++) {
                System.out.println("Enter grade for subject " + (j + 1) + ":");
                int grade;
                do {
                    grade = input.nextInt();

                    if (grade < 0 || grade > 100) {
                        System.out.println("Invalid grade. Please enter a valid grade for subject " + (j + 1)+ ": ");
                    }

                } while (grade < 0 || grade > 100);
                grades[i][j] = grade;
            }
        }

        int choice;
        do {
            System.out.println("\n1. Show All Students names");
            System.out.println("2. Show all Students grades in each subject.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students");
            System.out.println("0. Exit\n");

         choice = input.nextInt();

    switch (choice) {
        case 1 -> StudentsOperations.showStudentsNames(students);
        case 2 -> StudentsOperations.showStudentsGrades(students,grades);
        case 3 -> {
            input.nextLine();

            System.out.println("Enter student name:");
            String searchName = input.nextLine();

            StudentsOperations.searchStudent(searchName, students, grades);
        }
        case 4 -> StudentsOperations.countPassedStudents( students, grades);
        case 0 -> {
            System.out.println("Goodbye");
            break;
        }
        default -> System.out.print("Enter valid choice");

    }

}while(choice != 0 );
    }


}