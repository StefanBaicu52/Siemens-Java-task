package com.trainticket.service;

import com.trainticket.domain.Booking;
import com.trainticket.domain.Schedule;

public class EmailService {

    public void sendBookingConfirmation(Booking booking) {
        System.out.println("\n--- EMAIL TO: " + booking.getCustomerEmail() + " ---");
        System.out.println("Subject: Booking Confirmed - Ref#" + booking.getId());
        System.out.println("Dear " + booking.getCustomerName() + ",");
        System.out.println("Train  : " + booking.getSchedule().getTrain().getName());
        System.out.println("Route  : " + booking.getSchedule().getRoute().getName());
        System.out.println("Departs: " + booking.getSchedule().getDepartureTime());
        System.out.println("Tickets: " + booking.getNumberOfTickets());
        System.out.println("Ref#   : " + booking.getId());
        System.out.println("---\n");
    }

    public void sendDelayNotification(Booking booking, Schedule schedule, int delayMinutes) {
        System.out.println("\n--- DELAY EMAIL TO: " + booking.getCustomerEmail() + " ---");
        System.out.println("Train " + schedule.getTrain().getName() + " is delayed by " + delayMinutes + " minutes.");
        System.out.println("New departure: " + schedule.getDepartureTime().plusMinutes(delayMinutes));
        System.out.println("---\n");
    }
}
