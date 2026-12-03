
package com.example.marriagehall.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.example.marriagehall.dto.HallBookingDTO;
import com.example.marriagehall.service.MarriageHallService;

@RestController
@RequestMapping("/api/v1/hall-bookings")
public class MarriageHallController {

    private final MarriageHallService service;

    public MarriageHallController(MarriageHallService service) {
        this.service = service;
    }

    // Add booking
    @PostMapping
    public ResponseEntity<HallBookingDTO> addBooking(
            @Valid @RequestBody HallBookingDTO dto) {

        HallBookingDTO saved = service.addBooking(dto);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // Display all bookings
    @GetMapping
    public ResponseEntity<List<HallBookingDTO>> getAllBookings() {

        return ResponseEntity.ok(service.getAllBookings());
    }

    // Get booking by ID
    @GetMapping("/{id}")
    public ResponseEntity<HallBookingDTO> getBookingById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(service.getBookingById(id));
    }

    // Update booking
    @PutMapping("/{id}")
    public ResponseEntity<HallBookingDTO> updateBooking(
            @PathVariable Integer id,
            @Valid @RequestBody HallBookingDTO dto) {

        return ResponseEntity.ok(service.updateBooking(id, dto));
    }

    // Cancel booking
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelBooking(
            @PathVariable Integer id) {

        service.cancelBooking(id);

        return ResponseEntity.noContent().build();
    }

    // Date-wise report
    @GetMapping("/reports/dates")
    public ResponseEntity<List<HallBookingDTO>> getBookingsByDate(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end) {

        return ResponseEntity.ok(
                service.getBookingsByDate(start, end));
    }

    // Capacity-wise report
    @GetMapping("/reports/capacity")
    public ResponseEntity<List<HallBookingDTO>> getBookingsByCapacity(
            @RequestParam Integer minCapacity) {

        return ResponseEntity.ok(
                service.getBookingsByCapacity(minCapacity));
    }

    // Status-wise report
    @GetMapping("/reports/status")
    public ResponseEntity<List<HallBookingDTO>> getBookingsByStatus(
            @RequestParam String status) {

        return ResponseEntity.ok(
                service.getBookingsByStatus(status));
    }
}
