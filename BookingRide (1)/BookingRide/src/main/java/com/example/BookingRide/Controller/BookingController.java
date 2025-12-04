package com.example.BookingRide.Controller;
import com.example.BookingRide.Entity.BookingRequest;
import com.example.BookingRide.Entity.Rides;
import com.example.BookingRide.Entity.UserRequest;
import com.example.BookingRide.Service.BookingService;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book")
@CrossOrigin(origins="http://localhost:4200")
public class BookingController {
	
	@Autowired
	com.example.BookingRide.Service.BookingService BookingService;
	
	@PostMapping("/userlogin")
	public ResponseEntity<Integer> login(@RequestBody UserRequest request ){
		int result = BookingService.login(request);
		if(result != 0) {
			return new ResponseEntity<>(result,HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>(0,HttpStatus.BAD_REQUEST);
		}
	}
	@PostMapping("/offerride")
	public ResponseEntity<Rides> addride(@RequestBody BookingRequest request){
		return new ResponseEntity<>(BookingService.addride(request),HttpStatus.OK);
		
	}
	@GetMapping("/bookride")
	public ResponseEntity<String> addride(@RequestParam("userid") int userid, @RequestParam("bookingid") int bookingid){
		return new ResponseEntity<>(BookingService.bookride(userid,bookingid),HttpStatus.OK);
		
	}
	@GetMapping("/getbookings/{id}")
	public ResponseEntity<Set<Rides>> getrides(@PathVariable("id") int userid){
		return new ResponseEntity<>(BookingService.getrides(userid),HttpStatus.OK);
		
	}
	@GetMapping("/getrides")
	public ResponseEntity<List<Rides>> getallrides(){
		return new ResponseEntity<>(BookingService.getridedetails(),HttpStatus.OK);
	}
	

}
