package com.onsen.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.onsen.models.Onsens;
import com.onsen.repository.OnsensRepository;

@Service
public class OnsensService {
  
  @Autowired
  public OnsensRepository repo;

  public Onsens addOnsen(List<Onsens> onsen){
    repo.saveAll(onsen);
    return onsen.get(0);
  }

  public List<Onsens> getOnsens(){
    return repo.findAll();
  }
}
