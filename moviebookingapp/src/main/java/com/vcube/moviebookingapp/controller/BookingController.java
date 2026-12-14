
package com.vcube.moviebookingapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.vcube.moviebookingapp.entity.Booking;
import com.vcube.moviebookingapp.repository.BookingRepository;
import com.vcube.moviebookingapp.repository.MovieRepository;
import com.vcube.moviebookingapp.service.BookingService;

@Controller
public class BookingController {

    private final BookingRepository bookingRepository;
    private final MovieRepository movieRepository;
    private final BookingService bookingService;

    public BookingController(BookingRepository bookingRepository,
                             MovieRepository movieRepository,
                             BookingService bookingService) {
        this.bookingRepository = bookingRepository;
        this.movieRepository = movieRepository;
        this.bookingService = bookingService;
    }

    // View All Bookings
    @GetMapping("/bookings")
    public String viewBooking(Model model) {

        model.addAttribute("bookings", bookingRepository.findAll());

        return "bookings";
    }

    // Show Booking Form
    @GetMapping("/bookings/add")
    public String showBookingForm(
            @RequestParam(required = false) Long id,
            Model model) {

        model.addAttribute("movies", movieRepository.findAll());
        model.addAttribute("selectedMovieId", id);

        return "booking-form";
    }

    // Save Booking
    @PostMapping("/bookings/save")
    public String saveBooking(
            @ModelAttribute Booking booking,
            @RequestParam Long movieId,
            Model model) {

        try {

            bookingService.bookTicket(booking, movieId);

            return "redirect:/bookings";

        } catch (IllegalArgumentException e) {

            model.addAttribute("error", e.getMessage());
            model.addAttribute("booking", booking);
            model.addAttribute("movies", movieRepository.findAll());
            model.addAttribute("selectedMovieId", movieId);

            return "booking-form";
        }
    }

    // Cancel Booking
    @PostMapping("/bookings/cancel/{id}")
    public String cancelBooking(@PathVariable Long id) {

        bookingService.cancelBooking(id);

        return "redirect:/bookings";
    }
}
