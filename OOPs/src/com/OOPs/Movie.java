package com.OOPs;

public class Movie {
	
	private int movieId;
	private String movieName;
	private double ticketPrice;
	private int availableTicket;
	
	public Movie(int movieId, String movieName, double ticketPrice, int availableTicket) {
		super();
		this.movieId = movieId;
		this.movieName = movieName;
		this.ticketPrice = ticketPrice;
		this.availableTicket = availableTicket;
	}

	public int getMovieId() {
		return movieId;
	}

	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}

	public String getMovieName() {
		return movieName;
	}

	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}

	public double getTicketPrice() {
		return ticketPrice;
	}

	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}

	public int getAvailableTicket() {
		return availableTicket;
	}

	public void setAvailableTicket(int availableTicket) {
		this.availableTicket = availableTicket;
	}

	@Override
	public String toString() {
		return "Movie [movieId=" + movieId + ", movieName=" + movieName + ", ticketPrice=" + ticketPrice
				+ ", availableTicket=" + availableTicket + "]";
	}


}
