package com.wipro.fbs.entity;
public class Passenger{

   private String passengerId;
    private String name;
   private String contactNumber;

public Passenger(String passengerId, String name, String contactNumber){
        this.passengerId = passengerId;
        this.name = name;
        this.contactNumber = contactNumber;
 }

 public String getPassengerId(){
        return passengerId;
  }

public String getName(){
        return name;
    }

public String getContactNumber(){
        return contactNumber;
  }
}
