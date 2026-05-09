package com.trainticket.repository;

import com.trainticket.domain.Route;
import com.trainticket.domain.Schedule;
import com.trainticket.domain.Train;

import java.util.*;
import java.util.stream.Collectors;

public class ScheduleRepository implements IRepository<Schedule, String> {

    private final Map<String, Schedule> store = new LinkedHashMap<>();

    @Override
    public void save(Schedule schedule) { store.put(schedule.getId(), schedule); }

    @Override
    public Optional<Schedule> findById(String id) { return Optional.ofNullable(store.get(id)); }

    @Override
    public List<Schedule> findAll() { return new ArrayList<>(store.values()); }

    @Override
    public boolean deleteById(String id) { return store.remove(id) != null; }

    public List<Schedule> findByRoute(Route route) {
        return store.values().stream()
                .filter(s -> s.getRoute().equals(route))
                .collect(Collectors.toList());
    }

    public List<Schedule> findByTrain(Train train) {
        return store.values().stream()
                .filter(s -> s.getTrain().equals(train))
                .collect(Collectors.toList());
    }
}
