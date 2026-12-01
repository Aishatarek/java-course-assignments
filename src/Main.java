import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char[][] seats = new char[5][6];
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }
        String[] movieNames = {"Superman","Avatar","Minecraft","Inside Out","F1"};

        int choice;
        do {
            System.out.println("\n1. Display Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Show all movies.");
            System.out.println("5. Show number of available and booked seats");
            System.out.println("0. Exit\n");
         choice = input.nextInt();

    switch (choice) {
        case 1 -> CinemaOperations.displaySeats(seats);
        case 2 -> CinemaOperations.bookSeat(seats, input);
        case 3 -> CinemaOperations.cancelSeat(seats, input);
        case 4 -> CinemaOperations.displayMovies(movieNames);
        case 5 -> CinemaOperations.countSeats(seats);
        case 0 -> {
            System.out.println("goodbye");
            break;
        }
        default -> System.out.print("Enter valid choise");

    }

}while(choice != 0 );
    }


}