package com.mtbs;

import java.util.LinkedHashMap;

public class BookingService {
    LinkedHashMap<Integer, Customer> customers;
    LinkedHashMap<String, Movie> movies;
    LinkedHashMap<String, Show> shows;
    LinkedHashMap<String, Booking> bookings;

    public BookingService() {
        customers = new LinkedHashMap<>();
        movies = new LinkedHashMap<>();
        shows = new LinkedHashMap<>();
        bookings = new LinkedHashMap<>();
    }

    public void createCustomer(int cus_id, String cus_name) {
        if (customers.containsKey(cus_id)) {
            System.out.println("Customer ID already exists...");
        } else {
            Customer cus = new Customer(cus_id, cus_name);
            customers.put(cus_id, cus);
            System.out.println("Customer created successfully...");
        }
    }

    public void addMovie(String movieid, String moviename, String language, String genre) {
        if (movies.containsKey(movieid)) {
            System.out.println("Movie ID already exists...");
        } else {
            Movie movie = new Movie(movieid, moviename, language, genre);
            movies.put(movieid, movie);
            System.out.println("Movie added successfully...");
        }
    }

    
    public void createShow(String showId, String movieId, String showtime, int seats, double price) {
        if (!movies.containsKey(movieId)) {
            System.out.println("Movie ID does not exist...");
            return;
        }
        if (shows.containsKey(showId)) {
            System.out.println("Show ID already exists...");
        } else {
            Movie movie1 = movies.get(movieId);
            Show show = new Show(showId, showtime, movie1, seats, price);
            shows.put(showId, show);
            System.out.println("Show created successfully...");
        }
    }

    public void bookTicket(String bookingId, int cusId, String showId, int seatsToBook) {
        try {
            if (!customers.containsKey(cusId)) {
                throw new InvalidBookingException("Customer ID does not exist...");
            }
            if (!shows.containsKey(showId)) {
                throw new InvalidBookingException("Invalid Show ID...");
            }
            if (bookings.containsKey(bookingId)) {
                throw new InvalidBookingException("Booking ID already exists...");
            }

            Show show = shows.get(showId);
            if (seatsToBook <= 0 || show.getAvailableseats() < seatsToBook) {
                throw new InvalidBookingException(
                        "Requested seats not available. Available: " + show.getAvailableseats());
            }

            show.setAvailableseats(show.getAvailableseats() - seatsToBook);
            double totalAmount = seatsToBook * show.getTicketprice();

            Customer customer = customers.get(cusId);
            Booking booking = new Booking(bookingId, customer, show, seatsToBook, totalAmount);
            bookings.put(bookingId, booking);

            System.out.println("Ticket booked successfully! Total Amount: " + totalAmount);
        } catch (InvalidBookingException e) {
            System.out.println("Booking Failed: " + e.getMessage());
        }
    }

    public void viewShows() {
        if (shows.isEmpty()) {
            System.out.println("No shows available.");
            return;
        }
        for (Show show : shows.values()) {
            System.out.println(show);
        }
    }

    public void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        for (Booking booking : bookings.values()) {
            System.out.println(booking);
        }
    }

    public void cancelBooking(String bookingId) {
        if (bookings.containsKey(bookingId)) {
            Booking booking = bookings.get(bookingId);
            Show show = booking.getShow();
            show.setAvailableseats(show.getAvailableseats() + booking.getSeatsbooked());

            bookings.remove(bookingId);
            System.out.println("Booking cancelled and seats restored successfully...");
        } else {
            try {
                throw new InvalidBookingException("Invalid Booking ID...");
            } catch (InvalidBookingException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}