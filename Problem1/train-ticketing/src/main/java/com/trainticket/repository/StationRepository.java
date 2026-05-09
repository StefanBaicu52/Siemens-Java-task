package com.trainticket.repository;

import com.trainticket.domain.Station;

import java.util.*;

public class StationRepository implements IRepository<Station, String> {

    private final Map<String, Station> store = new LinkedHashMap<>();

    @Override
    public void save(Station station) { store.put(station.getId(), station); }

    @Override
    public Optional<Station> findById(String id) { return Optional.ofNullable(store.get(id)); }

    @Override
    public List<Station> findAll() { return new ArrayList<>(store.values()); }

    @Override
    public boolean deleteById(String id) { return store.remove(id) != null; }

    public Optional<Station> findByName(String name) {
        return store.values().stream()
                .filter(s -> s.getName().equalsIgnoreCase(name))
                .findFirst();
    }
}
