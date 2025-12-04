package com.example.BookingRide.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.BookingRide.Entity.Rides;
import com.example.BookingRide.Entity.Users;
@Repository
public interface RideRepository extends JpaRepository<Rides,Integer>{

}
