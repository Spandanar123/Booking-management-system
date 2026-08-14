package com.example.Booking_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.Booking_management_system.entity.Booking;
import com.example.Booking_management_system.exception.BookingNotFoundException;
import com.example.Booking_management_system.repository.BookingRepository;



@Service
public class BookingService {

	@Autowired
	private BookingRepository repo;
	
	public Booking createBooking(Booking book) {
		return repo.save(book);
	}
	
	 public Booking getBooking(int id) {
	        return repo.findById(id)
	                   .orElseThrow(() -> new BookingNotFoundException("Booking not found with id: " + id));
	    }

	    public List<Booking> getAllBookings() {
	        return repo.findAll();
	    }

	    public Booking updateBooking(int id, Booking booking) {
	        Booking existing = getBooking(id);
	        booking.setId(existing.getId());
	        return repo.save(booking);
	    }

	    public String deleteBooking(int id) {
	        getBooking(id);
	        repo.deleteById(id);
	        return "Booking deleted successfully";
	    }
}
