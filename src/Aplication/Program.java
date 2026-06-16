package Aplication;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import Model.entites.Reservation;
import Model.exceptions.DomainExceptions;

public class Program {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		try {
			System.out.print("Romm Number: ");
			int number = sc.nextInt();
			System.out.print("Check-in date dd/MM/yyyy: ");
			Date chekin = sdf.parse(sc.next());
			
			System.out.print("Check-out date dd/MM/yyyy: ");
			Date checkout = sdf.parse(sc.next());
			
			
			Reservation reservation = new Reservation (number, chekin, checkout);
			System.out.println("Reservation: "+ reservation);
			
			System.out.println();
			System.out.println("Enter data to update the reservation:");
			System.out.print("Check-in date dd/MM/yyyy: ");
			chekin = sdf.parse(sc.next());
			
			System.out.print("Check-out date dd/MM/yyyy: ");
			checkout = sdf.parse(sc.next());
			
			reservation.updateDte(chekin, checkout);
			
			System.out.println("Reservation: " + reservation);
		}
		catch(ParseException e){
			System.out.println("invalid date format");
		}
		catch(DomainExceptions e) {
			System.out.println("Error in reservation: " + e.getMessage());
		}
		catch (RuntimeException e) {
			System.out.println("Unexpected error");
		}
		
			
		
		
		
		
		sc.close();
	}

}
