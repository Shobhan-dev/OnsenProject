package com.onsen.controllers;

import org.springframework.web.bind.annotation.*;

import com.onsen.models.Onsens;
import com.onsen.service.OnsensService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/onsens")
public class OnsensController {
  @Autowired
  public OnsensService onsenServe;

  @PostMapping("/onsen")
  public Onsens createOnsen(@RequestBody List<Onsens> onsen){
    return onsenServe.addOnsen(onsen);
  }

  @GetMapping("/all")
  public List<Onsens> getAllOnsen(){
    return onsenServe.getOnsens();
  }

}
