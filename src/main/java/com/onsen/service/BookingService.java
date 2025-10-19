package com.onsen.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.onsen.models.BookingProcess;
import com.onsen.models.OnsenUserRegister;
import com.onsen.models.Onsens;
import com.onsen.repository.BookingRepo;
import com.onsen.repository.OnsenRepository;
import com.onsen.repository.OnsensRepository;

@Service
public class BookingService {
  
  @Autowired 
  BookingRepo repoBook;

  @Autowired
  OnsenRepository repoOnsenUser;

  @Autowired
  OnsensRepository repoOnsen;

  // @Autowired
  // BookingProcess book;

  public BookingProcess createBooking(String userId, Long id, BookingProcess booking){
    Optional<OnsenUserRegister> user = repoOnsenUser.findByUserId(userId);
    Optional<Onsens> onsen = repoOnsen.findById(id);
    booking.setFirstName(user.get().getFirstName());
    booking.setLastName(user.get().getLastName());
    booking.setOnsenName(onsen.get().getOnsenName());
    booking.setPricePerHour(onsen.get().getPricePerHour());

    return repoBook.save(booking);
  }

  public List<BookingProcess> getAllBookings(){
    return repoBook.findAll();
  }

}
