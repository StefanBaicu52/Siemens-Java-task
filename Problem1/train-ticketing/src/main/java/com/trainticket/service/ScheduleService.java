package com.trainticket.service;

import com.trainticket.domain.Route;
import com.trainticket.domain.Schedule;
import com.trainticket.domain.Train;
import com.trainticket.exception.AppException;
import com.trainticket.exception.NotFoundException;
import com.trainticket.repository.RouteRepository;
import com.trainticket.repository.ScheduleRepository;
import com.trainticket.repository.TrainRepository;

import java.time.LocalTime;
import java.util.List;

public class ScheduleService {

    private final ScheduleRepository scheduleRepo;
    private final TrainRepository trainRepo;
    private final RouteRepository routeRepo;

    public ScheduleService(ScheduleRepository scheduleRepo, TrainRepository trainRepo, RouteRepository routeRepo) {
        this.scheduleRepo = scheduleRepo;
        this.trainRepo = trainRepo;
        this.routeRepo = routeRepo;
    }

    public Schedule add(String id, String trainId, String routeId, LocalTime departure, LocalTime arrival) {
        if (scheduleRepo.findById(id).isPresent())
            throw new AppException("Schedule '" + id + "' already exists.");
        Train train = trainRepo.findById(trainId).orElseThrow(() -> new NotFoundException("Train", trainId));
        Route route = routeRepo.findById(routeId).orElseThrow(() -> new NotFoundException("Route", routeId));
        if (!arrival.isAfter(departure))
            throw new AppException("Arrival must be after departure.");
        Schedule schedule = new Schedule(id, train, route, departure, arrival);
        scheduleRepo.save(schedule);
        return schedule;
    }

    public Schedule getById(String id) {
        return scheduleRepo.findById(id).orElseThrow(() -> new NotFoundException("Schedule", id));
    }

    public List<Schedule> getAll() { return scheduleRepo.findAll(); }

    public void remove(String id) {
        if (!scheduleRepo.deleteById(id)) throw new NotFoundException("Schedule", id);
    }

    public Schedule updateTimes(String id, LocalTime departure, LocalTime arrival) {
        Schedule schedule = getById(id);
        if (!arrival.isAfter(departure)) throw new AppException("Arrival must be after departure.");
        schedule.setDepartureTime(departure);
        schedule.setArrivalTime(arrival);
        return schedule;
    }
}
