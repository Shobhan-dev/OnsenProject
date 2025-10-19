package com.onsen.repository;

import com.onsen.models.OnsenUserRegister;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OnsenRepository extends JpaRepository<OnsenUserRegister, Long>{

  Optional<OnsenUserRegister> findByUserId(String userId);
  void deleteByUserId(String userId);
}