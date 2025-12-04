package com.example.BookingRide.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BookingRide.Entity.BookingRequest;
import com.example.BookingRide.Entity.Rides;
import com.example.BookingRide.Entity.UserRequest;
import com.example.BookingRide.Entity.Users;

import jakarta.transaction.Transactional;
@Service
public class BookingService {
	@Autowired
	com.example.BookingRide.Repository.UserRepository UserRepository;
	@Autowired
	com.example.BookingRide.Repository.RideRepository RideRepository;

	public int login(UserRequest request) {
		Optional<Users> user = UserRepository.findByUsername(request.getUsername());
		
		if(user.get().getPassword().equals(request.getPassword())){
			return user.get().getUserid();
		}
		return 0;
	}

	public Rides addride(BookingRequest request) {
		Rides newride = new Rides();
		newride.setCar(request.getCar());
		newride.setDestination(request.getDestination());
		newride.setName(request.getName());
		newride.setSeatsAvailable(request.getSeatsAvailable());
		newride.setSource(request.getSource());
		//Users user = UserRepository.findById(request.getUserid()).get();
		//newride.getUsers().add(user);
		//user.getRides().add(newride);
		return RideRepository.save(newride);
	}
	public String bookride(int userid,int bookingid) {
		Users user = UserRepository.findById(userid).get();
		Rides ride = RideRepository.findById(bookingid).get();
		ride.setSeatsAvailable(ride.getSeatsAvailable()-1);
		ride.getUsers().add(user);
		user.getRides().add(ride);
		RideRepository.save(ride);
		UserRepository.save(user);
		return "Success";
		
	}

	public Set<Rides> getrides(int userid) {
		Users user = UserRepository.findById(userid).get();
		method();
		return user.getRides();
		
	}

	public List<Rides> getridedetails() {
		return RideRepository.findAll()
				;
	}
	@Transactional
	public void method() {
		System.out.println("dummy");
	}

}
