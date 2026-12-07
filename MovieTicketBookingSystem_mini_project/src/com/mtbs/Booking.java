package com.mtbs;

public class Booking {
    private String bookingid;
    private Customer customer;
    private Show show;
    private int seatsbooked;
    private double totalamount;

    public Booking(String bookingid, Customer customer, Show show, int seatsbooked, double totalamount) {
        super();
        this.bookingid = bookingid;
        this.customer = customer;
        this.show = show;
        this.seatsbooked = seatsbooked;
        this.totalamount = totalamount;
    }

    public String getBookingid() {
        return bookingid;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Show getShow() {
        return show;
    }

    public int getSeatsbooked() {
        return seatsbooked;
    }

    public double getTotalamount() {
        return totalamount;
    }

    @Override
    public String toString() {
        return "Booking [bookingid=" + bookingid + ", customer=" + customer.getName() + ", movie="
                + show.getMovie().getMoviename() + ", showtime=" + show.getShowtime() + ", seatsbooked="
                + seatsbooked + ", totalamount=" + totalamount + "]";
    }
}