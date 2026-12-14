
package com.vcube.moviebookingapp.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vcube.moviebookingapp.entity.Booking;
import com.vcube.moviebookingapp.entity.Movies;
import com.vcube.moviebookingapp.repository.BookingRepository;
import com.vcube.moviebookingapp.repository.MovieRepository;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final MovieRepository movieRepository;

    public BookingServiceImpl(
            BookingRepository bookingRepository,
            MovieRepository movieRepository) {

        this.bookingRepository = bookingRepository;
        this.movieRepository = movieRepository;
    }

    // Book Movie Tickets
    @Override
    @Transactional
    public Booking bookTicket(Booking booking, Long movieId) {

        // Retrieve Movie
        Movies movie = movieRepository.findById(movieId)
                .orElseThrow(() ->
                    new IllegalArgumentException("Movie not found"));

        // Validate Seats
        Integer requestedSeats = booking.getSeatsBooked();

        if (requestedSeats == null || requestedSeats <= 0) {
            throw new IllegalArgumentException(
                    "Please enter a valid number of seats");
        }

        if (requestedSeats > movie.getAvailableSeats()) {
            throw new IllegalArgumentException(
                    "Only " + movie.getAvailableSeats()
                    + " seats are available");
        }

        // Calculate Total Amount
        BigDecimal totalAmount = movie.getTicketPrice()
                .multiply(BigDecimal.valueOf(requestedSeats));

        // Reduce Available Seats
        movie.setAvailableSeats(
                movie.getAvailableSeats() - requestedSeats);

        // Set Booking Details
        booking.setMovie(movie);
        booking.setTotalAmount(totalAmount);
        booking.setBookingDate(LocalDateTime.now());

        // Save Movie and Booking
        movieRepository.save(movie);

        return bookingRepository.save(booking);
    }

    // Cancel Booking and Restore Seats
    @Override
    @Transactional
    public void cancelBooking(Long bookingId) {

        // Find Booking
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                    new IllegalArgumentException("Booking not found"));

        // Retrieve Associated Movie
        Movies movie = booking.getMovie();

        // Restore Available Seats
        movie.setAvailableSeats(
                movie.getAvailableSeats() + booking.getSeatsBooked());

        // Save Updated Movie
        movieRepository.save(movie);

        // Delete Booking
        bookingRepository.delete(booking);
    }
}
