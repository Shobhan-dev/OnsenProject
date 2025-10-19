package com.onsen.models;

// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;

public class OnsenLogin {
  // @Id
  // @GeneratedValue(strategy = GenerationType.IDENTITY)
  // private Long id;

  private String userId;
  private String userPassword;

  OnsenLogin(){}

  OnsenLogin(String userId, String userPassword){
    this.userId = userId;
    this.userPassword = userPassword;
  }

  // public void setId(Long id){
  //   this.id = id;
  // }

  // public Long getId(){
  //   return this.id;
  // }

  public void setUserId(String userId){
    this.userId = userId;
  }

  public void setUserPassword(String userPassword){
    this.userPassword = userPassword;
  }

  public String getUserId(){
    return this.userId;
  } 

  public String getUserPassword(){
    return this.userPassword;
  }

}
