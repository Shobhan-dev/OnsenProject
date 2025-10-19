package com.onsen.repository;

import com.onsen.models.BookingProcess;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepo extends JpaRepository<BookingProcess, Long>{
}