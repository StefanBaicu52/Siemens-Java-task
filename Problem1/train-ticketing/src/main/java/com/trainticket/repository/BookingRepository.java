package com.trainticket.repository;

import com.trainticket.domain.Booking;
import com.trainticket.domain.Schedule;
import com.trainticket.domain.Train;

import java.util.*;
import java.util.stream.Collectors;

public class BookingRepository implements IRepository<Booking, String> {

    private final Map<String, Booking> store = new LinkedHashMap<>();

    @Override
    public void save(Booking booking) { store.put(booking.getId(), booking); }

    @Override
    public Optional<Booking> findById(String id) { return Optional.ofNullable(store.get(id)); }

    @Override
    public List<Booking> findAll() { return new ArrayList<>(store.values()); }

    @Override
    public boolean deleteById(String id) { return store.remove(id) != null; }

    public List<Booking> findConfirmedBySchedule(Schedule schedule) {
        return store.values().stream()
                .filter(b -> b.getSchedule().equals(schedule) && b.getStatus() == Booking.Status.CONFIRMED)
                .collect(Collectors.toList());
    }

    public List<Booking> findByTrain(Train train) {
        return store.values().stream()
                .filter(b -> b.getSchedule().getTrain().equals(train))
                .collect(Collectors.toList());
    }

    public int countBookedSeats(Schedule schedule) {
        return findConfirmedBySchedule(schedule).stream()
                .mapToInt(Booking::getNumberOfTickets)
                .sum();
    }
}
