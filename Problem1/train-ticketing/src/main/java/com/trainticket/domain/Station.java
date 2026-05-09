package com.trainticket.domain;

import java.util.Objects;

public class Station {

    private final String id;
    private String name;
    private String city;

    public Station(String id, String name, String city) {
        this.id = id;
        this.name = name;
        this.city = city;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public void setName(String name) { this.name = name; }
    public void setCity(String city) { this.city = city; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Station s)) return false;
        return id.equals(s.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() { return name + " (" + city + ")"; }
}
