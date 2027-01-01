package com.driveease.car_rental;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingRepository bookingRepository;
    private final CarRepository carRepository;

    public BookingController(
            BookingRepository bookingRepository,
            CarRepository carRepository) {

        this.bookingRepository = bookingRepository;
        this.carRepository = carRepository;
    }

    // Get all bookings
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Get booking by ID
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id) {
        return bookingRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Create a booking
    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody Map<String, String> request) {

        try {
            Long carId = Long.parseLong(request.get("carId"));

            Car car = carRepository.findById(carId).orElse(null);

            if (car == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Car not found");
            }

            if (!car.isAvailable()) {
                return ResponseEntity.badRequest()
                        .body("Car is not available");
            }

            LocalDate startDate = LocalDate.parse(request.get("startDate"));
            LocalDate endDate = LocalDate.parse(request.get("endDate"));

            if (endDate.isBefore(startDate)) {
                return ResponseEntity.badRequest()
                        .body("End date cannot be before start date");
            }

            Booking booking = new Booking();
            booking.setCustomerName(request.get("customerName"));
            booking.setCustomerEmail(request.get("customerEmail"));
            booking.setStartDate(startDate);
            booking.setEndDate(endDate);
            booking.setCar(car);

            Booking savedBooking = bookingRepository.save(booking);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(savedBooking);

        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body("Invalid booking information");
        }
    }

    // Delete booking
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {

        if (!bookingRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        bookingRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}