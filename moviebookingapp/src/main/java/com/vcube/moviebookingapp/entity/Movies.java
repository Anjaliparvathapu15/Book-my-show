package com.vcube.moviebookingapp.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "movies")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Movies {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Movie name is required")
	@Column(name="movie_name", nullable=false)
	private String movieName;

	@NotBlank(message = "Language is required")
	private String language;

	@NotBlank(message = "Genre is required")
	private String genre;

	@NotNull(message = "Ticket Price is required")
	@DecimalMin(value = "0.01", message = "Ticket price must be positive")
	private BigDecimal ticketPrice;

	@NotNull
	@Min(value = 1, message = "Total seats must be atleast 1")
	@Column(name = "total_seats")
	private Integer totalSeats;

	
	@Min(value = 0, message = "Available seats cannot be negative")
	@Column(name = "available_seats")
	private Integer availableSeats;

}
