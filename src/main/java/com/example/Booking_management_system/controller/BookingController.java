package com.example.Booking_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Booking_management_system.entity.Booking;
import com.example.Booking_management_system.service.BookingService;

import jakarta.validation.Valid;

@RequestMapping("/bookings")
@RestController
public class BookingController {

	@Autowired
	private BookingService service;
	
	@PostMapping
	public Booking createBooking(@Valid @RequestBody Booking book) {
		return service.createBooking(book);
	}
	
	@GetMapping("/{id}")
    public Booking get(@PathVariable int id) {
        return service.getBooking(id);
    }

    @GetMapping
    public List<Booking> getAll() {
        return service.getAllBookings();
    }

    @PutMapping("/{id}")
    public Booking update(@PathVariable int id, @Valid @RequestBody Booking booking) {
        return service.updateBooking(id, booking);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return service.deleteBooking(id);
    }
	
}