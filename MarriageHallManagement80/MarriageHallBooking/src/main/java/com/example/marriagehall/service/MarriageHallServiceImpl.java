
package com.example.marriagehall.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.marriagehall.dto.HallBookingDTO;
import com.example.marriagehall.entity.MarriageHallBooking;
import com.example.marriagehall.repository.MarriageHallRepository;

@Service
public class MarriageHallServiceImpl implements MarriageHallService {

    private final MarriageHallRepository repository;

    public MarriageHallServiceImpl(MarriageHallRepository repository) {
        this.repository = repository;
    }

    // Convert Entity to DTO
    private HallBookingDTO convertToDTO(MarriageHallBooking booking) {

        HallBookingDTO dto = new HallBookingDTO();

        dto.setBookingID(booking.getBookingID());
        dto.setCustomerName(booking.getCustomerName());
        dto.setHallName(booking.getHallName());
        dto.setEventDate(booking.getEventDate());
        dto.setHallCapacity(booking.getHallCapacity());
        dto.setRentAmount(booking.getRentAmount());
        dto.setBookingStatus(booking.getBookingStatus());

        return dto;
    }

    // Convert DTO to Entity
    private MarriageHallBooking convertToEntity(HallBookingDTO dto) {

        MarriageHallBooking booking = new MarriageHallBooking();

        booking.setCustomerName(dto.getCustomerName());
        booking.setHallName(dto.getHallName());
        booking.setEventDate(dto.getEventDate());
        booking.setHallCapacity(dto.getHallCapacity());
        booking.setRentAmount(dto.getRentAmount());
        booking.setBookingStatus(dto.getBookingStatus());

        return booking;
    }

    // Check hall availability
    private void checkAvailability(HallBookingDTO dto, Integer id) {

        if ("CANCELLED".equalsIgnoreCase(dto.getBookingStatus())) {
            return;
        }

        boolean conflict;

        if (id == null) {

            conflict = repository
                .existsByHallNameIgnoreCaseAndEventDateAndBookingStatusNotIgnoreCase(
                    dto.getHallName(),
                    dto.getEventDate(),
                    "CANCELLED");

        } else {

            conflict = repository
                .existsByHallNameIgnoreCaseAndEventDateAndBookingIDNotAndBookingStatusNotIgnoreCase(
                    dto.getHallName(),
                    dto.getEventDate(),
                    id,
                    "CANCELLED");
        }

        if (conflict) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Hall is already booked on this date");
        }
    }

    // Add booking
    @Override
    public HallBookingDTO addBooking(HallBookingDTO dto) {

        checkAvailability(dto, null);

        MarriageHallBooking booking = convertToEntity(dto);

        MarriageHallBooking saved = repository.save(booking);

        return convertToDTO(saved);
    }

    // Display all bookings
    @Override
    public List<HallBookingDTO> getAllBookings() {

        return repository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Get booking by ID
    @Override
    public HallBookingDTO getBookingById(Integer id) {

        MarriageHallBooking booking = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Booking not found"));

        return convertToDTO(booking);
    }

    // Update booking
    @Override
    public HallBookingDTO updateBooking(Integer id, HallBookingDTO dto) {

        MarriageHallBooking booking = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Booking not found"));

        checkAvailability(dto, id);

        booking.setCustomerName(dto.getCustomerName());
        booking.setHallName(dto.getHallName());
        booking.setEventDate(dto.getEventDate());
        booking.setHallCapacity(dto.getHallCapacity());
        booking.setRentAmount(dto.getRentAmount());
        booking.setBookingStatus(dto.getBookingStatus());

        MarriageHallBooking updated = repository.save(booking);

        return convertToDTO(updated);
    }

    // Cancel booking
    @Override
    public void cancelBooking(Integer id) {

        MarriageHallBooking booking = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Booking not found"));

        booking.setBookingStatus("CANCELLED");

        repository.save(booking);
    }

    // Date-wise report
    @Override
    public List<HallBookingDTO> getBookingsByDate(
            LocalDate start, LocalDate end) {

        if (start.isAfter(end)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Start date must be before end date");
        }

        return repository.findByEventDateBetween(start, end)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Capacity-wise report
    @Override
    public List<HallBookingDTO> getBookingsByCapacity(Integer capacity) {

        if (capacity <= 50) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Minimum capacity must be greater than 50");
        }

        return repository.findByHallCapacityGreaterThanEqual(capacity)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Status-wise report
    @Override
    public List<HallBookingDTO> getBookingsByStatus(String status) {

        return repository.findByBookingStatusIgnoreCase(status)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }
}
