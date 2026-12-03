
package com.example.marriagehall.service;

import java.time.LocalDate;
import java.util.List;

import com.example.marriagehall.dto.HallBookingDTO;

public interface MarriageHallService {

    // Add booking
    HallBookingDTO addBooking(HallBookingDTO dto);

    // Display all bookings
    List<HallBookingDTO> getAllBookings();

    // Get booking by ID
    HallBookingDTO getBookingById(Integer id);

    // Update booking
    HallBookingDTO updateBooking(Integer id, HallBookingDTO dto);

    // Cancel booking
    void cancelBooking(Integer id);

    // Date-wise report
    List<HallBookingDTO> getBookingsByDate(
            LocalDate start, LocalDate end);

    // Capacity-wise report
    List<HallBookingDTO> getBookingsByCapacity(Integer capacity);

    // Status-wise report
    List<HallBookingDTO> getBookingsByStatus(String status);
}
