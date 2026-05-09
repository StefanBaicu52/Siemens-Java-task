package com.trainticket;

import com.trainticket.domain.*;
import com.trainticket.exception.NoRouteException;
import com.trainticket.repository.*;
import com.trainticket.service.JourneyService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JourneyServiceTest {

    private JourneyService journeyService;

    @BeforeEach
    void setUp() {
        StationRepository stationRepo   = new StationRepository();
        RouteRepository routeRepo       = new RouteRepository();
        ScheduleRepository scheduleRepo = new ScheduleRepository();

        Station bucharest = new Station("BUC", "Bucharest", "Bucharest");
        Station brasov    = new Station("BRA", "Brasov", "Brasov");
        Station cluj      = new Station("CLJ", "Cluj", "Cluj");

        stationRepo.save(bucharest);
        stationRepo.save(brasov);
        stationRepo.save(cluj);

        Train t1 = new Train("T1", "Express1", 100);
        Route r1 = new Route("R1", "Bucharest-Brasov");
        r1.addStation(bucharest); r1.addStation(brasov);
        routeRepo.save(r1);
        scheduleRepo.save(new Schedule("S1", t1, r1, LocalTime.of(7, 0), LocalTime.of(9, 30)));

        Train t2 = new Train("T2", "Express2", 100);
        Route r2 = new Route("R2", "Brasov-Cluj");
        r2.addStation(brasov); r2.addStation(cluj);
        routeRepo.save(r2);
        scheduleRepo.save(new Schedule("S2", t2, r2, LocalTime.of(10, 30), LocalTime.of(14, 0)));

        journeyService = new JourneyService(stationRepo, routeRepo, scheduleRepo);
    }

    @Test
    void directJourneyFound() {
        List<Journey> journeys = journeyService.findJourneys("Bucharest", "Brasov");
        assertFalse(journeys.isEmpty());
        assertTrue(journeys.stream().anyMatch(Journey::isDirect));
    }

    @Test
    void journeyWithTransferFound() {
        List<Journey> journeys = journeyService.findJourneys("Bucharest", "Cluj");
        assertTrue(journeys.stream().anyMatch(j -> j.getLegs().size() == 2));
    }

    @Test
    void noRouteThrowsException() {
        assertThrows(NoRouteException.class, () -> journeyService.findJourneys("Cluj", "Bucharest"));
    }

    @Test
    void transferIsTimeFeasible() {
        List<Journey> journeys = journeyService.findJourneys("Bucharest", "Cluj");
        for (Journey j : journeys) {
            if (j.getLegs().size() == 2) {
                assertTrue(j.getLegs().get(1).getSchedule().getDepartureTime()
                        .isAfter(j.getLegs().get(0).getSchedule().getArrivalTime()));
            }
        }
    }

    @Test
    void sameOriginAndDestinationThrows() {
        assertThrows(IllegalArgumentException.class, () -> journeyService.findJourneys("Bucharest", "Bucharest"));
    }
}
