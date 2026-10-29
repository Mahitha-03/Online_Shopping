package com.pro;

import java.util.Scanner;

public class FoodOrdering {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("-----Food Menu-----");
		System.out.println("1 . Pizza");
		System.out.println("2 . Burger  ");
		System.out.println("3 . Biryani ");
		System.out.println("4 . Noodles  ");
		
		System.out.println("Enter the choice:");
		int choice= sc.nextInt();
		
		System.out.println("Enter the Quantity:");
		int quan = sc.nextInt();
		
		double price;
		double totalBill;
		String item;
		
		switch(choice) {
		case 1 -> {
			System.out.println("Selected Item : pizza");
			System.out.println("price : 200");
			System.out.println("Quantity: " + quan);
			System.out.println("TotalBill :"  + (200 * quan));

		}
		case 2 -> {
			System.out.println("Selected Item : Burger");
			System.out.println("price : 120");
			System.out.println("Quantity: " + quan);
			System.out.println("TotalBill :"  + (120 * quan));

		}
		
		case 3 -> {
			System.out.println("Selected Item : Biryani");
			System.out.println("price : 180");
			System.out.println("Quantity: " + quan);
			System.out.println("TotalBill :"  + (180 * quan));

		}
		case 4 -> {
			System.out.println("Selected Item : Noodles");
			System.out.println("price : 100");
			System.out.println("Quantity: " + quan);
			System.out.println("TotalBill :"  + (100 * quan));

		}
		default -> System.out.println("invalid choice");
		

	}

}
}
