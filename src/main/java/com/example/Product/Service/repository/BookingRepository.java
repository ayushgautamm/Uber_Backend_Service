package com.example.Product.Service.repository;

import com.example.Product.Service.models.Booking;
import com.example.Product.Service.models.Driver;
import com.example.Product.Service.models.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long>
{
    List<Booking> findAllByDriverId(Long driverId);

    Optional<Booking> findById(Long bookingId);

    List<Booking> findAllByDriverIn(ArrayList<Driver> drivers);
}
