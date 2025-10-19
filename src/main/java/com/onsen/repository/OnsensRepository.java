package com.onsen.repository;

import com.onsen.models.Onsens;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OnsensRepository extends JpaRepository<Onsens, Long>{
  
  Optional<Onsens> findByCity(String city);
}