package com.trainticket.repository;

import com.trainticket.domain.Train;

import java.util.*;

public class TrainRepository implements IRepository<Train, String> {

    private final Map<String, Train> store = new LinkedHashMap<>();

    @Override
    public void save(Train train) { store.put(train.getId(), train); }

    @Override
    public Optional<Train> findById(String id) { return Optional.ofNullable(store.get(id)); }

    @Override
    public List<Train> findAll() { return new ArrayList<>(store.values()); }

    @Override
    public boolean deleteById(String id) { return store.remove(id) != null; }
}
