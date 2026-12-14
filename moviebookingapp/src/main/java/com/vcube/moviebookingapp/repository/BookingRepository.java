package com.vcube.moviebookingapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.moviebookingapp.entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {

	boolean existsByMovieId(Long movieId);
}
