package com.OOPs;

public class MovieBooking implements Booking{
	
	Movie[] movies = new Movie[10];
	int count = 0;
	@Override
	public void addMovie(Movie movie) {
		if(count < movies.length) {
			movies[count] = movie;
			count++;
			System.out.println("Movie Added Successfully");
		}
		else
		{
			System.out.println("You cant add the movie if is full");
		}
		
	}
	@Override
	public Movie findMovieById(int movieId) {
		for(int i = 0 ; i < count ; i++)
		{
			if(movies[i].getMovieId() == movieId) {
				return movies[i];
			}
		}
		
		return null;
	}
	@Override
	public void finadALl() {
		if(count == 0)
		{
			System.out.println("No Movies Available");
			return;
		}
		else {
			for(int i = 0 ; i < count; i++)
			{
				System.out.println("------------");
				System.out.println(movies[i]);
			}
		}
	}
	@Override
	public void updateMovie(int movieId, String movieName, double ticketPrice, int availableTicket) {
		Movie movie = findMovieById(movieId);
		if(movie != null)
		{
			movie.setMovieName(movieName);
			movie.setAvailableTicket(availableTicket);
			movie.setTicketPrice(ticketPrice);
			System.out.println("Movie added successfully");
			
		}
		else {
			System.out.println("Movie not found");
		}
		
	}
	@Override
	public void delete(int movieId) {
		int index = -1;
		for(int i = 0 ; i < count; i++)
		{
			if(movies[i].getMovieId() == movieId)
			{
				index = i;
				break;
			}
		}
		if(index !=-1)
		{
			for(int i = index ; i < count -1; i++)
			{
				movies[i] = movies[i+1];
			}
			movies[count-1] = null;
			count--;
			System.out.println("Movie deleted succesfully");
		}
		else {
			System.out.println("Movie not found");
		}
		
	}
	@Override
	public void bookTicket(int movieId, int tickets) {
		Movie movie = findMovieById(movieId);
		if(movie != null)
		{
			if(tickets > 0 && movie.getAvailableTicket() >= tickets)
			{
				movie.setAvailableTicket(movie.getAvailableTicket()-tickets);
				double bill = tickets * movie.getTicketPrice();
				System.out.println("Tickets booked successfully ");
				System.out.println("Total Bill : " + bill);
			}
			else
			{
				System.out.println("Insufficient Tickets :");
			}
		
		}
		else {
			System.out.println("Movie Not FOund");
		}
		
	}
	@Override
	public void cancelTicket(int movieId, int tickets) {
		Movie movie = findMovieById(movieId);
		if(movie != null)
		{
			if(tickets > 0)
			{
				movie.setAvailableTicket(movie.getAvailableTicket() + tickets);
			
				System.out.println("Tickets cancelled successfully ");
				;
			}
			else
			{
				System.out.println("Invalid Ticket quantity :");
			}
		
		}
		else {
			System.out.println("Movie Not FOund");
		}

			}
}
