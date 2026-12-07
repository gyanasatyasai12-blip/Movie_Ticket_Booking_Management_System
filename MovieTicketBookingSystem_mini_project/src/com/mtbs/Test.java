package com.mtbs;
import java.util.Scanner;
public class Test {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        BookingService service = new BookingService();

        while (true) {
            System.out.println("*************************");
            System.out.println("Welcome to Movie Ticket Booking System");
            System.out.println("1. Create Customer");
            System.out.println("2. Add Movie");
            System.out.println("3. Create Show");
            System.out.println("4. Book Ticket");
            System.out.println("5. View All Shows");
            System.out.println("6. View All Bookings");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Exit");
            System.out.println("*************************");
            System.out.print("Enter your choice: ");

            int choice = obj.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Customer ID: ");
                    int cusId = obj.nextInt();
                    System.out.print("Enter Customer Name: ");
                    String cusName = obj.next();
                    service.createCustomer(cusId, cusName);
                    break;

                case 2:
                    System.out.print("Enter Movie ID : ");
                    String movieId = obj.next();
                    System.out.print("Enter Movie Name : ");
                    String movieName = obj.next();
                    System.out.print("Enter Language: ");
                    String language = obj.next();
                    System.out.print("Enter Genre: ");
                    String genre = obj.next();
                    service.addMovie(movieId, movieName, language, genre);
                    break;

                case 3:
                    System.out.print("Enter Show ID : ");
                    String showId = obj.next();
                    System.out.print("Enter Movie ID : ");
                    movieId = obj.next();
                    System.out.print("Enter Show Time : ");
                    String showTime = obj.next();
                    System.out.print("Enter Total Seats: ");
                    int seats = obj.nextInt();
                    System.out.print("Enter Ticket Price: ");
                    double price = obj.nextDouble();
                    service.createShow(showId, movieId, showTime, seats, price);
                    break;

                case 4:
                    System.out.print("Enter Booking ID : ");
                    String bookingId = obj.next();
                    System.out.print("Enter Customer ID: ");
                    cusId = obj.nextInt();
                    System.out.print("Enter Show ID: ");
                    showId = obj.next();
                    System.out.print("Enter Number of Seats: ");
                    int seatsToBook = obj.nextInt();
                    service.bookTicket(bookingId, cusId, showId, seatsToBook);
                    break;

                case 5:
                    service.viewShows();
                    break;

                case 6:
                    service.viewBookings();
                    break;

                case 7:
                    System.out.print("Enter Booking ID to cancel: ");
                    bookingId = obj.next();
                    service.cancelBooking(bookingId);
                    break;

                case 8:
                    System.out.println("Exited...");
                    obj.close();
                    return;

                default:
                    System.out.println("Enter a valid choice");
            }
        }
    }
}