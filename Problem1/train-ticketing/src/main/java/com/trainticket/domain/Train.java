package com.trainticket.domain;

import java.util.Objects;

public class Train {

    private final String id;
    private String name;
    private int totalSeats;

    public Train(String id, String name, int totalSeats) {
        if (totalSeats <= 0) throw new IllegalArgumentException("Seats must be positive");
        this.id = id;
        this.name = name;
        this.totalSeats = totalSeats;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getTotalSeats() { return totalSeats; }
    public void setName(String name) { this.name = name; }

    public void setTotalSeats(int totalSeats) {
        if (totalSeats <= 0) throw new IllegalArgumentException("Seats must be positive");
        this.totalSeats = totalSeats;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Train t)) return false;
        return id.equals(t.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() { return name + " [" + id + "] - " + totalSeats + " seats"; }
}
