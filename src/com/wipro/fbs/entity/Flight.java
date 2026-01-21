package com.wipro.fbs.entity;
public class Flight {
    private String flightId;
    private String source;
    private String destination;
    private int totalSeats;
    private int availableSeats;
    private double baseFare;
 public Flight(String flightId, String source, String destination,int totalSeats, int availableSeats, double baseFare) {
        this.flightId = flightId;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.baseFare = baseFare;    }

 public String getFlightId(){
        return flightId;
  }

    public int getAvailableSeats(){
        return availableSeats;
 }

    public void setAvailableSeats(int seats){
        this.availableSeats = seats;
  }

    public double getBaseFare(){
        return baseFare;
    }
}
