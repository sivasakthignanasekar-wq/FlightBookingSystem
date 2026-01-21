package com.wipro.fbs.service;
import java.util.ArrayList;
import com.wipro.fbs.entity.*;
import com.wipro.fbs.util.*;
public class BookingService{

    private ArrayList<Passenger> passengers;
    private ArrayList<Flight> flights;
    private ArrayList<Booking> bookings;

    public BookingService(ArrayList<Passenger> passengers,ArrayList<Flight> flights,ArrayList<Booking> bookings){
        this.passengers = passengers;
        this.flights = flights;
        this.bookings = bookings;
}

 public boolean validatePassenger(String passengerId)
            throws InvalidPassengerException {
for (Passenger p : passengers){
            if (p.getPassengerId().equals(passengerId)){
                return true;
}
        }
throw new InvalidPassengerException();
    }
public Flight findFlight(String flightId)
            throws BookingOperationException {

        for (Flight f : flights) {
            if (f.getFlightId().equals(flightId)) {
                return f;
            }
        }
        throw new BookingOperationException();
    }

    public Booking bookFlight(String passengerId, String flightId, String date)
            throws Exception {

        validatePassenger(passengerId);
        Flight flight = findFlight(flightId);

        if (flight.getAvailableSeats() <= 0) {
            throw new FlightFullException();
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        double fare = calculateFare(flight);

        String bookingId = "B" + (bookings.size() + 1);
        Booking booking = new Booking(bookingId, passengerId,
                flightId, fare, date);

        bookings.add(booking);
        return booking;
    }

    public double calculateFare(Flight flight) {
        return flight.getBaseFare() + 500; // tax
    }

    public void cancelBooking(String bookingId)
            throws BookingNotFoundException {

        for (Booking b : bookings) {
            if (b.getBookingId().equals(bookingId)) {
                bookings.remove(b);
                return;
            }
        }
        throw new BookingNotFoundException();
    }

    public void printPassengerBookings(String passengerId) {
        for (Booking b : bookings) {
            if (b.getPassengerId().equals(passengerId)) {
                System.out.println("Booking ID: " + b.getBookingId()
                        + ", Flight: " + b.getFlightId()
                        + ", Fare: " + b.getFare());
            }
        }
    }
}
