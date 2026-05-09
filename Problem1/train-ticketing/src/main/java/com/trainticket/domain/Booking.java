package com.trainticket.domain;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Booking {

    public enum Status { CONFIRMED, CANCELLED }

    private final String id;
    private final Schedule schedule;
    private final String customerName;
    private final String customerEmail;
    private final int numberOfTickets;
    private final LocalDateTime bookedAt;
    private Status status;

    public Booking(Schedule schedule, String customerName, String customerEmail, int numberOfTickets) {
        if (numberOfTickets <= 0) throw new IllegalArgumentException("Tickets must be positive");
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.schedule = schedule;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.numberOfTickets = numberOfTickets;
        this.bookedAt = LocalDateTime.now();
        this.status = Status.CONFIRMED;
    }

    public String getId() { return id; }
    public Schedule getSchedule() { return schedule; }
    public String getCustomerName() { return customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public int getNumberOfTickets() { return numberOfTickets; }
    public LocalDateTime getBookedAt() { return bookedAt; }
    public Status getStatus() { return status; }
    public void cancel() { this.status = Status.CANCELLED; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Booking b)) return false;
        return id.equals(b.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return "Booking#" + id + " | " + customerName + " | " + schedule.getTrain().getName() + " | x" + numberOfTickets;
    }
}
