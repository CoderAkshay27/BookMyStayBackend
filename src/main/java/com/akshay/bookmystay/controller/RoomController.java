package com.akshay.bookmystay.controller;

import com.akshay.bookmystay.dto.RoomDTO;
import com.akshay.bookmystay.service.RoomService;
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
@RequestMapping("/api/v1/rooms")
@Tag(name = "Room Management", description = "APIs for managing hotel rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @PostMapping
    @Operation(summary = "Create a room", description = "Creates a new room for the specified hotel.")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Room created successfully"), @ApiResponse(responseCode = "400", description = "Invalid room data"), @ApiResponse(responseCode = "404", description = "Hotel not found"), @ApiResponse(responseCode = "500", description = "Internal server error")})
    public ResponseEntity<RoomDTO> createRoom(@Parameter(description = "Hotel ID") @RequestParam Long hotelId, @Valid @RequestBody RoomDTO roomDTO) {

        RoomDTO createdRoom = roomService.createRoom(hotelId, roomDTO);
        return new ResponseEntity<>(createdRoom, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all rooms", description = "Retrieves all rooms across hotels.")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Rooms retrieved successfully"), @ApiResponse(responseCode = "500", description = "Internal server error")})
    public ResponseEntity<List<RoomDTO>> getAllRooms() {
        List<RoomDTO> rooms = roomService.getAllRooms();
        return ResponseEntity.ok(rooms);
    }
}