package com.vcube.moviebookingapp.service;

import com.vcube.moviebookingapp.entity.Booking;


public interface BookingService {	
	
	public abstract Booking bookTicket(Booking booking,Long movieId);
	public abstract void cancelBooking(Long bookingId);
		
}
