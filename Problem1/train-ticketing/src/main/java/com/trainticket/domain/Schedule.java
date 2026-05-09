package com.trainticket.domain;

import java.time.LocalTime;
import java.util.Objects;

public class Schedule {

    private final String id;
    private final Train train;
    private final Route route;
    private LocalTime departureTime;
    private LocalTime arrivalTime;

    public Schedule(String id, Train train, Route route, LocalTime departureTime, LocalTime arrivalTime) {
        this.id = id;
        this.train = train;
        this.route = route;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
    }

    public String getId() { return id; }
    public Train getTrain() { return train; }
    public Route getRoute() { return route; }
    public LocalTime getDepartureTime() { return departureTime; }
    public LocalTime getArrivalTime() { return arrivalTime; }
    public void setDepartureTime(LocalTime t) { this.departureTime = t; }
    public void setArrivalTime(LocalTime t) { this.arrivalTime = t; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Schedule s)) return false;
        return id.equals(s.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return "[" + id + "] " + train.getName() + " | " + route.getName() + " | " + departureTime + " -> " + arrivalTime;
    }
}
