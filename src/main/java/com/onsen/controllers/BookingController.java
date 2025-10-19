package com.onsen.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.onsen.models.BookingProcess;
import com.onsen.service.BookingService;

@RestController
@RequestMapping("/book")
public class BookingController {

  @Autowired
  BookingService bookServe;
  
  @PostMapping("/{userId}/{id}")
  public BookingProcess doBook(@PathVariable String userId ,@PathVariable Long id ,@RequestBody BookingProcess booking){
    return bookServe.createBooking(userId, id, booking);
  }

  @GetMapping("/all")
  public List<BookingProcess> getBookings(){
    return bookServe.getAllBookings();
  }
}
