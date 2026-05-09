package com.trainticket.repository;

import com.trainticket.domain.Route;
import com.trainticket.domain.Station;

import java.util.*;
import java.util.stream.Collectors;

public class RouteRepository implements IRepository<Route, String> {

    private final Map<String, Route> store = new LinkedHashMap<>();

    @Override
    public void save(Route route) { store.put(route.getId(), route); }

    @Override
    public Optional<Route> findById(String id) { return Optional.ofNullable(store.get(id)); }

    @Override
    public List<Route> findAll() { return new ArrayList<>(store.values()); }

    @Override
    public boolean deleteById(String id) { return store.remove(id) != null; }

    public List<Route> findByStation(Station station) {
        return store.values().stream()
                .filter(r -> r.getStations().contains(station))
                .collect(Collectors.toList());
    }

    public List<Route> findConnecting(Station from, Station to) {
        return store.values().stream()
                .filter(r -> r.connectsInOrder(from, to))
                .collect(Collectors.toList());
    }
}
