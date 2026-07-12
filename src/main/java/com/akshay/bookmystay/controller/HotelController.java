package com.akshay.bookmystay.controller;

import com.akshay.bookmystay.dto.HotelDTO;
import com.akshay.bookmystay.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/hotels")
@Tag(name = "Hotel Management", description = "APIs for managing hotels")
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @PostMapping
    @Operation(summary = "Create a hotel", description = "Creates a new hotel with the provided details.")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Hotel created successfully"), @ApiResponse(responseCode = "400", description = "Invalid hotel data"), @ApiResponse(responseCode = "500", description = "Internal server error")})
    public ResponseEntity<HotelDTO> createHotel(@Valid @RequestBody HotelDTO hotelDTO) {
        HotelDTO createdHotel = hotelService.createHotel(hotelDTO);
        return new ResponseEntity<>(createdHotel, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all hotels", description = "Retrieves all available hotels.")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Hotels retrieved successfully"), @ApiResponse(responseCode = "500", description = "Internal server error")})
    public ResponseEntity<List<HotelDTO>> getAllHotels() {
        List<HotelDTO> hotels = hotelService.getAllHotels();
        return ResponseEntity.ok(hotels);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get hotel by ID", description = "Retrieves a hotel using its unique ID.")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Hotel retrieved successfully"), @ApiResponse(responseCode = "404", description = "Hotel not found"), @ApiResponse(responseCode = "500", description = "Internal server error")})
    public ResponseEntity<HotelDTO> getHotelById(@Parameter(description = "Unique hotel ID") @PathVariable Long id) {

        HotelDTO hotel = hotelService.getHotelById(id);
        return ResponseEntity.ok(hotel);
    }
}