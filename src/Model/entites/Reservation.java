package Model.entites;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import Model.exceptions.DomainExceptions;

public class Reservation {
	private Integer rooNumber;
	private Date chekin;
	private Date checkout;
	
	private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

	public Reservation(Integer rooNumber, Date chekin, Date checkout) {
		if (!checkout.after(chekin)) {
			throw new DomainExceptions ("Checkout date must be after checkin date");
			
		}
		
		this.rooNumber = rooNumber;
		this.chekin = chekin;
		this.checkout = checkout;
	}

	public Integer getRooNumber() {
		return rooNumber;
	}

	public void setRooNumber(Integer rooNumber) {
		this.rooNumber = rooNumber;
	}

	public Date getChekin() {
		return chekin;
	}

	public Date getCheckout() {
		return checkout;
	}
	
	public long duration() {
		long diff = checkout.getTime() - chekin.getTime();
		return TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
	}
	public void updateDte(Date chekin, Date checkout) {
		Date now = new Date();
		if (!checkout.after(chekin)) {
			throw new DomainExceptions ("Error in reservation: Checkout date must be after checkin date");
			
		}
		if(checkout.before(now) || checkout.before(now)) {
			throw new DomainExceptions ("Error in reservation: Reservation dates for update must be future dates");
		}
				
		this.chekin = chekin;
		this.checkout = checkout;
		
	}
	
	@Override
	public String toString() {
		return "Room "
				+ rooNumber
				+ ", check-in: "
				+ sdf.format(chekin)
				+ ", check-out: "
				+ sdf.format(checkout)
				+ ", "
				+ duration()
				+ " nights";
	}
	
	
	
}
