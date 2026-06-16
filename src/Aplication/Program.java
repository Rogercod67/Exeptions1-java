package Aplication;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import Model.entites.Reservation;

public class Program {

	public static void main(String[] args) throws ParseException {
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		System.out.print("Romm Number: ");
		int number = sc.nextInt();
		System.out.print("Check-in date dd/MM/yyyy: ");
		Date chekin = sdf.parse(sc.next());
		
		System.out.print("Check-out date dd/MM/yyyy: ");
		Date checkout = sdf.parse(sc.next());
		
		if (!checkout.after(chekin)) {
			System.out.println("Error in reservation: Checkout date must be after checkin date");
			
		}
		else {
			Reservation reservation = new Reservation (number, chekin, checkout);
			System.out.println("Reservation: "+ reservation);
			
			System.out.println();
			System.out.println("Enter data to update the reservation:");
			System.out.print("Check-in date dd/MM/yyyy: ");
			chekin = sdf.parse(sc.next());
			
			System.out.print("Check-out date dd/MM/yyyy: ");
			checkout = sdf.parse(sc.next());
			
			Date now = new Date();
			if (!checkout.after(chekin)) {
				System.out.println("Error in reservation: Checkout date must be after checkin date");
				
			}
			else if(checkout.before(now) || checkout.before(now)) {
				System.out.println("Error in reservation: Reservation dates for update must be future dates");
			}
			
			else {
				reservation.updateDte(chekin, checkout);
				System.out.println("Reservation: " + reservation);
			}
			
		}
		
		
		
		
		sc.close();
	}

}
