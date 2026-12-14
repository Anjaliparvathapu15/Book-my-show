
package com.vcube.moviebookingapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.vcube.moviebookingapp.entity.Movies;
import com.vcube.moviebookingapp.repository.BookingRepository;
import com.vcube.moviebookingapp.repository.MovieRepository;

import jakarta.validation.Valid;

@Controller
public class MovieController {

    private final MovieRepository movieRepository;
    private final BookingRepository bookingRepository;

    public MovieController(MovieRepository movieRepository,
                           BookingRepository bookingRepository) {

        this.movieRepository = movieRepository;
        this.bookingRepository = bookingRepository;
    }

    // Home Page
    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("movies", movieRepository.findAll());

        return "index";
    }

    // View All Movies
    @GetMapping("/movies")
    public String viewMovies(Model model) {

        model.addAttribute("movies", movieRepository.findAll());

        return "movies";
    }

    // Add Movie Form
    @GetMapping("/movies/add")
    public String addMovie(Model model) {

        model.addAttribute("movie", new Movies());

        return "movie-form";
    }

    // Save Movie
    @PostMapping("/movies/save")
    public String saveMovie(
            @Valid @ModelAttribute("movie") Movies movie,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "movie-form";
        }

        // New Movie
        if (movie.getId() == null) {

            movie.setAvailableSeats(movie.getTotalSeats());

        } else {

            // Existing Movie
            Movies existing = movieRepository.findById(movie.getId())
                    .orElseThrow();

            int alreadyBooked =
                    existing.getTotalSeats() - existing.getAvailableSeats();

            if (movie.getTotalSeats() < alreadyBooked) {

                result.rejectValue(
                        "totalSeats",
                        "invalid",
                        "Total seats cannot be less than already booked seats"
                );

                return "movie-form";
            }

            movie.setAvailableSeats(
                    movie.getTotalSeats() - alreadyBooked
            );
        }

        movieRepository.save(movie);

        return "redirect:/movies";
    }

    // Edit Movie
    @GetMapping("/movies/edit/{id}")
    public String editMovie(
            @PathVariable Long id,
            Model model) {

        Movies movie = movieRepository.findById(id)
                .orElseThrow();

        model.addAttribute("movie", movie);

        return "movie-form";
    }

    // Delete Movie
    @PostMapping("/movies/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {

        if (bookingRepository.existsByMovieId(id)) {

            return "redirect:/movies?error=bookings";
        }

        movieRepository.deleteById(id);

        return "redirect:/movies";
    }
}
