package com.trainticket.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Route {

    private final String id;
    private String name;
    private final List<Station> stations = new ArrayList<>();

    public Route(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Station> getStations() { return Collections.unmodifiableList(stations); }

    public void addStation(Station station) {
        if (stations.contains(station))
            throw new IllegalArgumentException("Station already in route: " + station.getName());
        stations.add(station);
    }

    public boolean removeStation(Station station) {
        return stations.remove(station);
    }

    public boolean connectsInOrder(Station from, Station to) {
        int fromIdx = stations.indexOf(from);
        int toIdx = stations.indexOf(to);
        return fromIdx != -1 && toIdx != -1 && fromIdx < toIdx;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Route r)) return false;
        return id.equals(r.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() { return name; }
}
