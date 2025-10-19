package com.onsen.controllers;

import com.onsen.service.OnsenUserRegService;
import com.onsen.models.OnsenUserRegister;
import com.onsen.models.OnsenLogin;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;


@RestController
@RequestMapping("/onsenuser")
public class UserController{

  @Autowired
  public OnsenUserRegService userService;

  @GetMapping("/all")
  public List<OnsenUserRegister> getUsers(){
    return userService.getAllUser();
  }

// This is to input multiple users object.
  // @PostMapping("/user")
  // public List<OnsenUserRegister> registerUser(@RequestBody List<OnsenUserRegister> user){
  //   return userService.createUser(user);
  // }

  // Single user object
  @PostMapping("/user")
  public OnsenUserRegister registerUser(@RequestBody OnsenUserRegister user){
    return userService.createUser(user);
  }

  @PostMapping("/login")
  public boolean isValidUser(@RequestBody OnsenLogin isValid){
    return userService.isUserExist(isValid);
  }

  @PutMapping("/update/{id}")
  public OnsenUserRegister updateUser(@PathVariable Long id, @RequestBody OnsenUserRegister updateUser){
    return userService.update(id,updateUser);
  }

  @DeleteMapping("delete/{id}")
  public Optional<OnsenUserRegister> deleteUser(@PathVariable Long id){
    return userService.removeUser(id);
  }
}