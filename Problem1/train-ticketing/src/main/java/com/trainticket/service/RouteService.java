package com.trainticket.service;

import com.trainticket.domain.Route;
import com.trainticket.domain.Station;
import com.trainticket.exception.AppException;
import com.trainticket.exception.NotFoundException;
import com.trainticket.repository.RouteRepository;
import com.trainticket.repository.StationRepository;

import java.util.List;

public class RouteService {

    private final StationRepository stationRepo;
    private final RouteRepository routeRepo;

    public RouteService(StationRepository stationRepo, RouteRepository routeRepo) {
        this.stationRepo = stationRepo;
        this.routeRepo = routeRepo;
    }

    public Station addStation(String id, String name, String city) {
        if (stationRepo.findById(id).isPresent())
            throw new AppException("Station '" + id + "' already exists.");
        Station station = new Station(id, name, city);
        stationRepo.save(station);
        return station;
    }

    public Station getStation(String id) {
        return stationRepo.findById(id).orElseThrow(() -> new NotFoundException("Station", id));
    }

    public Station getStationByName(String name) {
        return stationRepo.findByName(name).orElseThrow(() -> new NotFoundException("Station", name));
    }

    public List<Station> getAllStations() { return stationRepo.findAll(); }

    public void removeStation(String id) {
        if (!stationRepo.deleteById(id)) throw new NotFoundException("Station", id);
    }

    public Route addRoute(String id, String name) {
        if (routeRepo.findById(id).isPresent())
            throw new AppException("Route '" + id + "' already exists.");
        Route route = new Route(id, name);
        routeRepo.save(route);
        return route;
    }

    public Route getRoute(String id) {
        return routeRepo.findById(id).orElseThrow(() -> new NotFoundException("Route", id));
    }

    public List<Route> getAllRoutes() { return routeRepo.findAll(); }

    public void removeRoute(String id) {
        if (!routeRepo.deleteById(id)) throw new NotFoundException("Route", id);
    }

    public void addStationToRoute(String routeId, String stationId) {
        Route route = getRoute(routeId);
        Station station = getStation(stationId);
        route.addStation(station);
    }

    public void removeStationFromRoute(String routeId, String stationId) {
        Route route = getRoute(routeId);
        Station station = getStation(stationId);
        if (!route.removeStation(station))
            throw new AppException("Station '" + stationId + "' not in route '" + routeId + "'.");
    }
}
