package com.onsen.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Onsens{
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String onsenName, onsenDescription, onsenAddress, onsenAddressCity, onsenAddressPrefecture, onsenAddressPostal, onsenImagePath;
  private float pricePerHour;

  Onsens(){}

  Onsens(String onsenName, String onsenDescription, String onsenAddress, String onsenAddressCity, String onsenAddressPrefecture, String onsenAddressPostal, String onsenImagePath, float pricePerHour){
    this.onsenName = onsenName;
    this.onsenDescription = onsenDescription;
    this.onsenAddress = onsenAddress;
    this.onsenAddressCity = onsenAddressCity;
    this.onsenAddressPrefecture = onsenAddressPrefecture;
    this.onsenAddressPostal = onsenAddressPostal;
    this.onsenImagePath = onsenImagePath;
    this.pricePerHour = pricePerHour;
  }

  public void setOnsenName(String onsenName){
     this.onsenName = onsenName;
  }

  public void setOnsenDescription(String onsenDescription){
     this.onsenDescription = onsenDescription;
  }

  public void setOnsenAddress(String onsenAddress){
     this.onsenAddress = onsenAddress;
  }

  public void setOnsenAddressCity(String onsenAddressCity){
     this.onsenAddressCity = onsenAddressCity;
  }

  public void setOnsenAddressPrefecture(String onsenAddressPrefecture){
     this.onsenAddressPrefecture = onsenAddressPrefecture;
  }

  public void setOnsenAddressPostal(String onsenAddressPostal){
     this.onsenAddressPostal = onsenAddressPostal;
  }

  public void setOnsenImagePath(String onsenImagePath){
     this.onsenImagePath = onsenImagePath;
  }

  public void setPricePerHour(float pricePerHour){
     this.pricePerHour = pricePerHour;
  }

  public String getOnsenName(){
    return this.onsenName;
  }

  public String getOnsenDescription(){
    return this.onsenDescription;
  }

  public String getOnsenAddress(){
    return this.onsenAddress;
  }

  public String getOnsenAddressCity(){
    return this.onsenAddressCity;
  }

  public String getOnsenAddressPostal(){
    return this.onsenAddressPostal;
  }

  public String getOnsenAddressPrefecture(){
    return this.onsenAddressPrefecture;
  }

  public String getOnsenImagePath(){
    return this.onsenImagePath;
  }

  public float getPricePerHour(){
    return this.pricePerHour;
  }

  
}

// Sample Onsens List
/* 
 * [
  {
    "onsenName": "Kusatsu Onsen",
    "onsenDescription": "One of Japan’s most famed onsens; steeped in tradition, high acidity spring water, Yubatake in town center.",
    "onsenAddress": "28 Kusatsu, Agatsuma District, Gunma 377-1711, Japan",
    "onsenAddressCity": "Kusatsu",
    "onsenAddressPrefecture": "Gunma",
    "onsenAddressPostal": "377-1711",
    "onsenImagePath": "images/kusatsu.jpg",
    "pricePerHour": 1100
  },
  {
    "onsenName": "Gensen Ichinoyu (Kusatsu)",
    "onsenDescription": "A well‑known ryokan in Kusatsu with direct hot spring access.",
    "onsenAddress": "135 Kusatsu, Agatsuma District, Gunma 377-1711, Japan",
    "onsenAddressCity": "Kusatsu",
    "onsenAddressPrefecture": "Gunma",
    "onsenAddressPostal": "377-1711",
    "onsenImagePath": "images/gensen_ichinoyu.jpg",
    "pricePerHour": 1200
  },
  {
    "onsenName": "Kusatsu Netsunoyu",
    "onsenDescription": "Historic public bath in Kusatsu Onsen area.",
    "onsenAddress": "414 Kusatsu, Agatsuma District, Gunma 377-1711, Japan",
    "onsenAddressCity": "Kusatsu",
    "onsenAddressPrefecture": "Gunma",
    "onsenAddressPostal": "377-1711",
    "onsenImagePath": "images/netsunoyu.jpg",
    "pricePerHour": 900
  },
  {
    "onsenName": "Noboribetsu Manseikaku",
    "onsenDescription": "Ryokan in Noboribetsu Onsen district, Hokkaido.",
    "onsenAddress": "21 Noboribetsu-onsen-machi, Noboribetsu, Hokkaido 059-0551, Japan",
    "onsenAddressCity": "Noboribetsu",
    "onsenAddressPrefecture": "Hokkaido",
    "onsenAddressPostal": "059-0551",
    "onsenImagePath": "images/noboribetsu_manseikaku.jpg",
    "pricePerHour": 1600
  },
  {
    "onsenName": "Noboribetsu Grand Hotel",
    "onsenDescription": "Large hotel in Noboribetsu Onsen resort area.",
    "onsenAddress": "154 Noboribetsu Onsen-cho, Noboribetsu, Hokkaido 059-0551, Japan",
    "onsenAddressCity": "Noboribetsu",
    "onsenAddressPrefecture": "Hokkaido",
    "onsenAddressPostal": "059-0551",
    "onsenImagePath": "images/noboribetsu_grand.jpg",
    "pricePerHour": 1700
  },
  {
    "onsenName": "Noboribetsu Onsen Hanayura",
    "onsenDescription": "Elegant ryokan in Noboribetsu with private open-air baths.",
    "onsenAddress": "100 Noboribetsu Onsen-cho, Noboribetsu, Hokkaido 059-0551, Japan",
    "onsenAddressCity": "Noboribetsu",
    "onsenAddressPrefecture": "Hokkaido",
    "onsenAddressPostal": "059-0551",
    "onsenImagePath": "images/hanayura.jpg",
    "pricePerHour": 1500
  }
]

 */