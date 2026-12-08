package com.OOPs;

public interface Booking {
	
	void addMovie(Movie movie);
	Movie findMovieById(int movieId);
	void finadALl();
	void updateMovie(int movieId , String movieName, double ticketPrice, int availableTicket);
	void delete(int movieId);
	void bookTicket(int movieId, int tickets);
	void cancelTicket(int movieId , int tickets);

}
