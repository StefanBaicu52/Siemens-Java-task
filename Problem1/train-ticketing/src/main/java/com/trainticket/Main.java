package com.trainticket;

import com.trainticket.domain.*;
import com.trainticket.repository.*;
import com.trainticket.service.*;
import com.trainticket.ui.ConsoleMenu;

import java.time.LocalTime;

public class Main {

    public static void main(String[] args) {
        StationRepository stationRepo   = new StationRepository();
        TrainRepository trainRepo       = new TrainRepository();
        RouteRepository routeRepo       = new RouteRepository();
        ScheduleRepository scheduleRepo = new ScheduleRepository();
        BookingRepository bookingRepo   = new BookingRepository();

        TrainService trainService       = new TrainService(trainRepo);
        RouteService routeService       = new RouteService(stationRepo, routeRepo);
        ScheduleService scheduleService = new ScheduleService(scheduleRepo, trainRepo, routeRepo);
        EmailService emailService       = new EmailService();
        BookingService bookingService   = new BookingService(bookingRepo, scheduleRepo, trainRepo, emailService);
        JourneyService journeyService   = new JourneyService(stationRepo, routeRepo, scheduleRepo);

        seedData(trainService, routeService, scheduleService);

        new ConsoleMenu(bookingService, journeyService, trainService, routeService, scheduleService).start();
    }

    private static void seedData(TrainService trainService, RouteService routeService, ScheduleService scheduleService) {
        routeService.addStation("BUC", "Bucharest Nord", "Bucharest");
        routeService.addStation("PLO", "Ploiesti Sud", "Ploiesti");
        routeService.addStation("BRA", "Brasov", "Brasov");
        routeService.addStation("SIN", "Sinaia", "Sinaia");
        routeService.addStation("CLJ", "Cluj-Napoca", "Cluj-Napoca");
        routeService.addStation("DEJ", "Dej", "Dej");
        routeService.addStation("BIS", "Bistrita", "Bistrita");

        trainService.add("IR1535", "Intercity Carpati", 120);
        trainService.add("R4021",  "Regio Prahova", 80);
        trainService.add("IC531",  "Intercity Transilvania", 150);

        routeService.addRoute("R1", "Bucharest - Brasov");
        routeService.addStationToRoute("R1", "BUC");
        routeService.addStationToRoute("R1", "PLO");
        routeService.addStationToRoute("R1", "BRA");

        routeService.addRoute("R2", "Brasov - Sinaia");
        routeService.addStationToRoute("R2", "BRA");
        routeService.addStationToRoute("R2", "SIN");

        routeService.addRoute("R3", "Cluj-Napoca - Bistrita");
        routeService.addStationToRoute("R3", "CLJ");
        routeService.addStationToRoute("R3", "DEJ");
        routeService.addStationToRoute("R3", "BIS");

        routeService.addRoute("R4", "Brasov - Cluj-Napoca");
        routeService.addStationToRoute("R4", "BRA");
        routeService.addStationToRoute("R4", "CLJ");

        scheduleService.add("SCH001", "IR1535", "R1", LocalTime.of(7, 0),  LocalTime.of(9, 30));
        scheduleService.add("SCH002", "IR1535", "R1", LocalTime.of(14, 0), LocalTime.of(16, 30));
        scheduleService.add("SCH003", "R4021",  "R2", LocalTime.of(10, 0), LocalTime.of(11, 0));
        scheduleService.add("SCH004", "IC531",  "R3", LocalTime.of(8, 0),  LocalTime.of(10, 30));
        scheduleService.add("SCH005", "IC531",  "R3", LocalTime.of(15, 0), LocalTime.of(17, 30));
        scheduleService.add("SCH006", "IR1535", "R4", LocalTime.of(10, 30), LocalTime.of(14, 0));
    }
}
