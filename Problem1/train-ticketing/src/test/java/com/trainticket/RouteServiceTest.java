package com.trainticket;

import com.trainticket.exception.AppException;
import com.trainticket.exception.NotFoundException;
import com.trainticket.repository.RouteRepository;
import com.trainticket.repository.StationRepository;
import com.trainticket.service.RouteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RouteServiceTest {

    private RouteService routeService;

    @BeforeEach
    void setUp() {
        routeService = new RouteService(new StationRepository(), new RouteRepository());
    }

    @Test
    void addAndRetrieveStation() {
        routeService.addStation("BUC", "Bucharest Nord", "Bucharest");
        assertEquals("Bucharest Nord", routeService.getStation("BUC").getName());
    }

    @Test
    void duplicateStationThrows() {
        routeService.addStation("BUC", "Bucharest Nord", "Bucharest");
        assertThrows(AppException.class, () -> routeService.addStation("BUC", "Other", "City"));
    }

    @Test
    void stationsInRoutePreserveOrder() {
        routeService.addStation("A", "Alpha", "CityA");
        routeService.addStation("B", "Beta", "CityB");
        routeService.addStation("C", "Gamma", "CityC");
        routeService.addRoute("R1", "A-C");
        routeService.addStationToRoute("R1", "A");
        routeService.addStationToRoute("R1", "B");
        routeService.addStationToRoute("R1", "C");

        var stations = routeService.getRoute("R1").getStations();
        assertEquals("A", stations.get(0).getId());
        assertEquals("C", stations.get(2).getId());
    }

    @Test
    void removeStationFromRoute() {
        routeService.addStation("A", "Alpha", "CityA");
        routeService.addStation("B", "Beta", "CityB");
        routeService.addRoute("R1", "A-B");
        routeService.addStationToRoute("R1", "A");
        routeService.addStationToRoute("R1", "B");
        routeService.removeStationFromRoute("R1", "B");
        assertEquals(1, routeService.getRoute("R1").getStations().size());
    }

    @Test
    void getUnknownRouteThrows() {
        assertThrows(NotFoundException.class, () -> routeService.getRoute("GHOST"));
    }
}
