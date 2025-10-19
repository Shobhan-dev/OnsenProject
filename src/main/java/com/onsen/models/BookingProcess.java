package com.onsen.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class BookingProcess {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private byte noOfPeople;
  private float pricePerHour;
  private String bookingStatus, firstName, lastName, onsenName;

  // @Autowired
  // OnsenUserRegister user;


  BookingProcess(){}

  BookingProcess(String firstName, String lastName, String onsenName, float pricePerHour, byte noOfPeople, String bookingStatus){
    this.firstName = firstName;
    this.lastName = lastName;
    this.onsenName = onsenName;
    this.pricePerHour = pricePerHour;
    this. noOfPeople = noOfPeople;
    this.bookingStatus = bookingStatus;
  }

  public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getOnsenName() {
        return onsenName;
    }
    public void setOnsenName(String onsenName) {
        this.onsenName = onsenName;
    }

    public float getPricePerHour() {
        return pricePerHour;
    }
    public void setPricePerHour(float pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public byte getNoOfPeople() {
        return noOfPeople;
    }
    public void setNoOfPeople(byte noOfPeople) {
        this.noOfPeople = noOfPeople;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }
    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

}
