package com.onsen.service;

import com.onsen.repository.OnsenRepository;
import com.onsen.repository.OnsensRepository;
import com.onsen.models.OnsenUserRegister;
import com.onsen.models.Onsens;
import com.onsen.models.OnsenLogin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class OnsenUserRegService{

  @Autowired
  private OnsenRepository repo;

  @Autowired
  private OnsensRepository repoOnsen;

  // Single user object
  public OnsenUserRegister createUser(OnsenUserRegister user){
    return repo.save(user);
  }

  // For multiple users object
  // public List<OnsenUserRegister> createUser(List<OnsenUserRegister> user){
  //   return repo.saveAll(user);
  // }

  public Optional<OnsenUserRegister> removeUser(Long userId){
    // System.out.println("user: "+ userId);
    // System.out.println(repo.findByUserId(userId).isPresent());
    Optional<OnsenUserRegister> user = repo.findById(userId);
	  repo.deleteById(userId);
    // System.out.println(repo.findByUserId(userId).isPresent());
    // if(repo.findByUserId(userId).isEmpty()){
    //   return "User removed";
    // }
    // else 
    return user;
  }

  public List<OnsenUserRegister> getAllUser(){
    return repo.findAll();
  }

  public OnsenUserRegister update(Long id, OnsenUserRegister userUpdate){
    OnsenUserRegister user =  repo.findById(id).map(u -> {
      u.setUserId(userUpdate.getUserId());
      u.setFirstName(userUpdate.getFirstName());
      u.setLastName(userUpdate.getLastName());
      u.setEmail(userUpdate.getEmail());
      u.setPassWord(userUpdate.getPassWord());
      u.setCity(userUpdate.getCity());
      u.setPrefecture(userUpdate.getPrefecture());
      u.setPhone(userUpdate.getPhone());
      return u;
    }).orElse(null);
    return repo.save(user);
  }

  public boolean isUserExist(OnsenLogin isValid){
    Optional<OnsenUserRegister> user = repo.findByUserId(isValid.getUserId());
    // boolean user = repo.findByUserId(isValid.getUserId()).filter(u -> u.getPassWord().equals(isValid.getUserPassword())).isPresent();
    // System.out.println("found user: " + user);
    // if(user.isPresent()){
    //   System.out.println("DB password:" + user.get().getPassWord());
    //   System.out.println("Input Password:" + isValid.getUserPassword());
    // }
    return user.filter(u -> u.getPassWord().equals(isValid.getUserPassword())).isPresent();
    // if (!user) {
      
    // }
    // Optional<OnsenUserRegister> userCity = repo.findByUserId(isValid.getUserId());
    // Optional<Onsens> homePage = repoOnsen.findByCity(userCity.get().getCity());
    // return homePage;

  }
}