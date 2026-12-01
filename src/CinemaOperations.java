import java.util.Scanner;

public class CinemaOperations {
    public static void displaySeats(char[][] seats) {

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();

        }
    }

    public static int[] enterSeat(Scanner input) {

        System.out.println("Enter seat number (11 to 56):");

        int seat;
        int row;
        int column;

        do {
            seat = input.nextInt();

            row = seat / 10;
            column = seat % 10;

            if (row < 1 || row > 5 || column < 1 || column > 6) {
                System.out.println("Invalid Seat. Please enter a valid seat number:");
            }

        } while (row < 1 || row > 5 || column < 1 || column > 6);

        return new int[]{row, column};
    }
    public static void bookSeat(char[][] seats, Scanner input) {
        int[] seat = enterSeat(input);

        int row = seat[0];
        int column = seat[1];

        if (seats[row-1][column-1] == 'O') {
            seats[row-1][column-1] = 'X';
            System.out.println("your seat is reserved");
        } else {
            System.out.println("its reserved");
        }
    }

    public static void cancelSeat(char[][] seats, Scanner input) {
        int[] seat = enterSeat(input);

        int row = seat[0];
        int column = seat[1];

        if (seats[row-1][column-1] == 'X') {
            seats[row-1][column-1] = 'O';
            System.out.println("your seat is canceled");
        } else {
            System.out.println("its not reserved");
        }
    }

    public static void displayMovies(String[] movieNames) {
        for(int i = 0; i < movieNames.length; i++) {
            System.out.println(movieNames[i]);
        }
    }

    public static void countSeats(char[][] seats) {

        int availableSeats = 0;
        int reservedSeats = 0;

        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == 'O') {
                    availableSeats++;
                } else {
                    reservedSeats++;
                }
            }

        }
        System.out.println("available seats count is: " + availableSeats);

        System.out.println("reserved seats count is: " + reservedSeats);
        int numberOfSeats = seats.length * seats[0].length;
        float occupancyPercent = (float) reservedSeats / numberOfSeats;
        if (occupancyPercent > 0.80) {
            System.out.println("Almost Full");
        }
    }
}
