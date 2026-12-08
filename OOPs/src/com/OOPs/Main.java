package com.OOPs;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		Booking booking = new MovieBooking();
		int choice;
		boolean flag = true;
		while(flag) {
			System.out.println("\n -------- Movie Ticket Booking System -----------");
			System.out.println("1. Add Movie");
			System.out.println("2. Find Movie By Id ");
			System.out.println("3. FInd All Movies ");
			System.out.println("4. Update Movie");
			System.out.println("5. Delete Movie");
			System.out.println("6. Book Ticket ");
			System.out.println("7. Cancel Ticket");
			System.out.println("8. Exit");
			System.out.println("Enter your Choice :");
			choice = s.nextInt();
			switch(choice)
			{
			case 1 ->{
				System.out.println("Enter MovieId:");
				int id = s.nextInt();
				s.nextLine();
				System.out.println("Enter a movieName :");
				String movieName = s.nextLine();
				System.out.println("Enter a ticket price:");
				double price = s.nextDouble();
				System.out.println("Enter availabe tickets :");
				int avaTicket = s.nextInt();
				Movie movie = new Movie(id, movieName, price, avaTicket);
				booking.addMovie(movie);
				
			}
			case 2->{
				System.out.println("Enter Movie Id:");
				int searchId = s.nextInt();
				Movie result = booking.findMovieById(searchId);
				if(result != null)
				{
					System.out.println(result);
				}
				else {
					System.out.println("Movie not found");
				}
				break;
				
			}
			case 3->{
				booking.finadALl();
				
			}
			case 4 ->{
				System.out.println("Enter Movie ID:");
				int updateId = s.nextInt();
				s.nextLine();
				System.out.println("Enter New Movie: ");
				String newName = s.nextLine();
				System.out.print("Enter New Ticket Price: ");
                double newPrice = s.nextDouble();

                System.out.print("Enter Available Tickets: ");
                int newAvailable = s.nextInt();

                booking.updateMovie(
                    updateId, newName, newPrice, newAvailable
                );
			}
			case 5->{
				System.out.println("ENter movie Id:");
				int deleteId = s.nextInt();
				booking.delete(deleteId);
			}
			case 6->{
				System.out.println("Enter Movie Id ");
				int bookId = s.nextInt();
				System.out.println("Enter number of tickets :");
				int bookTickets = s.nextInt();
				booking.bookTicket(bookId, bookTickets);
			}
			case 7->{
				System.out.println("Enter movie id :");
				int cancelId = s.nextInt();
				System.out.println("Enter number of tickets:");
				int cancelTickets = s.nextInt();
				booking.cancelTicket(cancelId, cancelTickets);
			}
			case 8->
			{
				System.out.println("Thank you");
				flag = false;
				
			}
			default ->{
				System.out.println("Invalid choice! ");
			}
			
			}
			
		}
		
		
	}

}
