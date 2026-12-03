
package com.example.marriagehall.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.marriagehall.entity.MarriageHallBooking;

public interface MarriageHallRepository
        extends JpaRepository<MarriageHallBooking, Integer> {

    // Find bookings between two dates
    List<MarriageHallBooking> findByEventDateBetween(
            LocalDate start, LocalDate end);

    // Find halls with minimum capacity
    List<MarriageHallBooking> findByHallCapacityGreaterThanEqual(
            Integer capacity);

    // Find bookings by status
    List<MarriageHallBooking> findByBookingStatusIgnoreCase(
            String status);

    // Check whether a hall is already booked
    boolean existsByHallNameIgnoreCaseAndEventDateAndBookingStatusNotIgnoreCase(
            String hallName,
            LocalDate eventDate,
            String status);

    // Check availability while updating an existing booking
    boolean existsByHallNameIgnoreCaseAndEventDateAndBookingIDNotAndBookingStatusNotIgnoreCase(
            String hallName,
            LocalDate eventDate,
            Integer bookingID,
            String status);
}
