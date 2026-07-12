package com.akshay.bookmystay.controller;

import com.akshay.bookmystay.dto.BookingDTO;
import com.akshay.bookmystay.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bookings")
@Tag(name = "Booking Management", description = "APIs for managing room bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    @Operation(summary = "Create a booking", description = "Creates a new room booking after validating availability.")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Booking created successfully"), @ApiResponse(responseCode = "400", description = "Invalid booking request"), @ApiResponse(responseCode = "404", description = "Room not found"), @ApiResponse(responseCode = "409", description = "Room already booked for the selected dates"), @ApiResponse(responseCode = "500", description = "Internal server error")})
    public ResponseEntity<BookingDTO> createBooking(@Valid @RequestBody BookingDTO bookingDTO) {
        BookingDTO createdBooking = bookingService.createBooking(bookingDTO);
        return new ResponseEntity<>(createdBooking, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all bookings", description = "Retrieves all room bookings.")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Bookings retrieved successfully"), @ApiResponse(responseCode = "500", description = "Internal server error")})
    public ResponseEntity<List<BookingDTO>> getAllBookings() {
        List<BookingDTO> bookings = bookingService.getAllBookings();
        return ResponseEntity.ok(bookings);
    }
}