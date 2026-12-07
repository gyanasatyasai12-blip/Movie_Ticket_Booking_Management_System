package com.mtbs;
public class Show {
	private String showid;
	private String showtime;
	private Movie movie;
	private int availableseats;
	private double ticketprice;
	public Show(String showid, String showtime, Movie movie, int availableseats, double ticketprice) {
		super();
		this.showid = showid;
		this.showtime = showtime;
		this.movie = movie;
		this.availableseats = availableseats;
		this.ticketprice = ticketprice;
	}
	public String getShowid() {
		return showid;
	}
	public void setShowid(String showid) {
		this.showid = showid;
	}
	public String getShowtime() {
		return showtime;
	}
	public void setShowtime(String showtime) {
		this.showtime = showtime;
	}
	public Movie getMovie() {
		return movie;
	}
	public void setMovie(Movie movie) {
		this.movie = movie;
	}
	public int getAvailableseats() {
		return availableseats;
	}
	public void setAvailableseats(int availableseats) {
		this.availableseats = availableseats;
	}
	public double getTicketprice() {
		return ticketprice;
	}
	public void setTicketprice(double ticketprice) {
		this.ticketprice = ticketprice;
	}
	@Override
	public String toString() {
		return "Show [showid=" + showid + ", showtime=" + showtime + ", movie=" + movie.getMoviename() + ", availableseats="
				+ availableseats + ", ticketprice=" + ticketprice + "]";
	}
	
	

}
