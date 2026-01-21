package com.wipro.fbs.entity;

public class Booking{

    private String bookingId;
    private String passengerId;
    private String flightId;
    private double fare;
    private String travelDate;

public Booking(String bookingId, String passengerId,String flightId, double fare, String travelDate){
        this.bookingId = bookingId;
        this.passengerId = passengerId;
        this.flightId = flightId;
        this.fare = fare;
        this.travelDate = travelDate;
 }

public String getBookingId(){
        return bookingId;
}
public String getPassengerId(){
        return passengerId;
    }

public String getFlightId(){
        return flightId;
    }
public double getFare(){
        return fare;
 }
public String getTravelDate(){
        return travelDate;
    }
}
