package com.trainticket.service;

import com.trainticket.domain.Journey;
import com.trainticket.domain.Route;
import com.trainticket.domain.Schedule;
import com.trainticket.domain.Station;
import com.trainticket.exception.NoRouteException;
import com.trainticket.repository.RouteRepository;
import com.trainticket.repository.ScheduleRepository;
import com.trainticket.repository.StationRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class JourneyService {

    private final StationRepository stationRepo;
    private final RouteRepository routeRepo;
    private final ScheduleRepository scheduleRepo;

    public JourneyService(StationRepository stationRepo, RouteRepository routeRepo, ScheduleRepository scheduleRepo) {
        this.stationRepo = stationRepo;
        this.routeRepo = routeRepo;
        this.scheduleRepo = scheduleRepo;
    }

    public List<Journey> findJourneys(String fromName, String toName) {
        Station from = stationRepo.findByName(fromName)
                .orElseThrow(() -> new NoRouteException(fromName, toName));
        Station to = stationRepo.findByName(toName)
                .orElseThrow(() -> new NoRouteException(fromName, toName));

        if (from.equals(to)) throw new IllegalArgumentException("Origin and destination cannot be the same.");

        List<Journey> results = new ArrayList<>();
        results.addAll(findDirect(from, to));
        results.addAll(findWithOneTransfer(from, to));

        if (results.isEmpty()) throw new NoRouteException(fromName, toName);
        return results;
    }

    private List<Journey> findDirect(Station from, Station to) {
        List<Journey> results = new ArrayList<>();
        for (Route route : routeRepo.findConnecting(from, to)) {
            for (Schedule schedule : scheduleRepo.findByRoute(route)) {
                Journey journey = new Journey();
                journey.addLeg(new Journey.Leg(schedule, from, to));
                results.add(journey);
            }
        }
        return results;
    }

    private List<Journey> findWithOneTransfer(Station from, Station to) {
        List<Journey> results = new ArrayList<>();

        for (Map.Entry<Station, List<Schedule>> entry : getReachableFrom(from).entrySet()) {
            Station transfer = entry.getKey();
            if (transfer.equals(from) || transfer.equals(to)) continue;

            List<Route> secondLegRoutes = routeRepo.findConnecting(transfer, to);
            if (secondLegRoutes.isEmpty()) continue;

            for (Schedule firstLeg : entry.getValue()) {
                for (Route secondRoute : secondLegRoutes) {
                    for (Schedule secondLeg : scheduleRepo.findByRoute(secondRoute)) {
                        if (secondLeg.getDepartureTime().isAfter(firstLeg.getArrivalTime())) {
                            Journey journey = new Journey();
                            journey.addLeg(new Journey.Leg(firstLeg, from, transfer));
                            journey.addLeg(new Journey.Leg(secondLeg, transfer, to));
                            results.add(journey);
                        }
                    }
                }
            }
        }
        return results;
    }

    private Map<Station, List<Schedule>> getReachableFrom(Station origin) {
        Map<Station, List<Schedule>> reachable = new LinkedHashMap<>();
        for (Route route : routeRepo.findByStation(origin)) {
            List<Station> stops = route.getStations();
            int originIdx = stops.indexOf(origin);
            for (int i = originIdx + 1; i < stops.size(); i++) {
                reachable.computeIfAbsent(stops.get(i), k -> new ArrayList<>())
                         .addAll(scheduleRepo.findByRoute(route));
            }
        }
        return reachable;
    }
}
