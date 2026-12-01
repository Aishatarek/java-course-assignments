public class StudentsOperations {


    public static void showStudentsNames(String[] students) {

        for (int i = 0; i < students.length; i++) {
                System.out.println(students[i]);

        }
    }


    public static void showStudentsGrades(String[] students,int[][] grades) {
        for (int i = 0; i < students.length; i++) {
            System.out.println("student name:"+ students[i]);

            for (int j = 0; j < grades[i].length; j++) {
                System.out.println(" grade for subject " + (j + 1) + ":" +  grades[i][j] );

            }
        }
    }
    public static void searchStudent(String searchName,String[] students,int[][] grades) {
        boolean found = false;

        for (int i = 0; i < students.length; i++) {

            if (students[i].equalsIgnoreCase(searchName)) {

                found = true;

                System.out.println("Student Name: " + students[i]);

                for (int j = 0; j < grades[i].length; j++) {
                    System.out.println("Subject " + (j + 1) + ": " + grades[i][j]);
                }

                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    public static void countPassedStudents(String[] students, int[][] grades) {

        int passedStudents = 0;

        for (int i = 0; i < students.length; i++) {

            boolean passed = true;

            for (int j = 0; j < grades[i].length; j++) {

                if (grades[i][j] < 50) {
                    passed = false;
                    break;
                }
            }

            if (passed) {
                passedStudents++;
            }
        }

        System.out.println("Number of passed students: " + passedStudents);


        for (int j = 0; j < grades[0].length; j++) {

            int sum = 0;

            for (int i = 0; i < students.length; i++) {
                sum += grades[i][j];
            }

            double average = (double) sum / students.length;

            System.out.println("Average of subject " + (j + 1) + ": " + average);
        }


        for (int j = 0; j < grades[0].length; j++) {

            int highest = grades[0][j];

            for (int i = 1; i < students.length; i++) {

                if (grades[i][j] > highest) {
                    highest = grades[i][j];
                }
            }

            System.out.println("Highest grade in subject " + (j + 1) + ": " + highest);
        }


        for (int i = 0; i < students.length; i++) {

            System.out.println("Student: " + students[i]);

            for (int j = 0; j < grades[i].length; j++) {

                int grade = grades[i][j];
                char letterGrade;

                if (grade >= 85) {
                    letterGrade = 'A';
                } else if (grade >= 75) {
                    letterGrade = 'B';
                } else if (grade >= 65) {
                    letterGrade = 'C';
                } else if (grade >= 50) {
                    letterGrade = 'D';
                } else {
                    letterGrade = 'F';
                }

                System.out.println("Subject " + (j + 1) + ": " + letterGrade);
            }
        }
    }


}
