package com.onsen.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class OnsenUserRegister {
	
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String firstName, lastName, userId, email, passWord, city, prefecture;
  private Long phone;

  public OnsenUserRegister(){}

  OnsenUserRegister(String firstName, String lastName, String userId, String email, String passWord, String city, String prefecture, Long phone){
    this.firstName = firstName;
    this.lastName = lastName;
    this.userId = userId;
    this.email = email;
    this.passWord = passWord;
    this.phone = phone;
	  this.city = city;
	  this.prefecture = prefecture;
  }
  
  public void setId(Long id){
    this.id = id;
  }

  public void setFirstName(String firstName){
    this.firstName = firstName;
  }

  public void setLastName(String lastName){
    this.lastName = lastName;
  }
  
  public void setUserId(String userId){
    this.userId = userId;
  }
  
  public void setEmail(String email){
    this.email = email;
  }
  
  public void setPassWord(String passWord){
    this.passWord = passWord;
  }
  
  public void setCity(String city){
    this.city = city;
  }
  
  public void setPrefecture(String prefecture){
    this.prefecture = prefecture;
  }
  
  public void setPhone(Long phone){
    this.phone = phone;
  }
  
  public Long getId(){
    return id;
  }

  public String getFirstName(){
    return firstName;
  }

  public String getLastName(){
    return lastName;
  }
  
  public String getUserId(){
    return userId;
  }
  
  public String getEmail(){
    return email;
  }
  
  public String getPassWord(){
    return passWord;
  }
  
  public String getCity(){
    return city;
  }
  
  public String getPrefecture(){
    return prefecture;
  }
  
  public Long getPhone(){
    return phone;
  }
}

/* Sample Users
 * [
    {
        "firstName": "Madara",
        "lastName": "Uchiha",
        "userId": "madchad",
        "email": "madchad@konoha.com",
        "passWord": "beathashirama",
        "city": "chiba",
        "prefecture": "Tokyo",
        "phone": 8129993627
    },
    {
        "firstName": "Hashirama",
        "lastName": "Senju",
        "userId": "godofshinobi",
        "email": "goofleafd@konoha.com",
        "passWord": "later",
        "city": "Nara",
        "prefecture": "Tokyo",
        "phone": 8129991732
    }
]
 */