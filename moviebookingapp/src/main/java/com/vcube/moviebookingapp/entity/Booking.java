package com.vcube.moviebookingapp.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="bookings")
@Setter 
@Getter
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message="Mobile number is requied")
    @Column(name = "customer_name" ,nullable=false)
    private String customerName;
    
    @NotBlank(message="Mobile number is required")
    @Column(nullable=false)
    private String mobile;
    
    @NotNull(message="Number of seats is required")
    @Min(value=1,message="Atleast one ticket is required")
    @Column(name="seats_booked")
    private Integer seatsBooked;
    
    @NotNull(message = "Total amount is required")
    @Column(name = "total_amount")
    private BigDecimal totalAmount;
    
    @Column(name = "booking_date")
    private LocalDateTime bookingDate;

    @NotNull(message = "Movie is required")
    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movies movie;

}


