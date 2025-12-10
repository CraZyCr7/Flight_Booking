package com.skylink.demo.repository;

import com.skylink.demo.entity.Booking;
import com.skylink.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    Optional<Booking> findByPnr(String pnr);

    List<Booking> findByCustomer(User customer);
}
