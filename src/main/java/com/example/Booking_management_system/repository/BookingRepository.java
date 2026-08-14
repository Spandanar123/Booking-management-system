package com.example.Booking_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Booking_management_system.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

}
