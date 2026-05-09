package com.trainticket.ui;

import com.trainticket.domain.Booking;
import com.trainticket.domain.Journey;
import com.trainticket.domain.Schedule;
import com.trainticket.exception.AppException;
import com.trainticket.service.*;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {

    private static final String ADMIN_PASSWORD = "admin123";

    private final BookingService bookingService;
    private final JourneyService journeyService;
    private final TrainService trainService;
    private final RouteService routeService;
    private final ScheduleService scheduleService;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleMenu(BookingService bookingService, JourneyService journeyService,
                       TrainService trainService, RouteService routeService,
                       ScheduleService scheduleService) {
        this.bookingService = bookingService;
        this.journeyService = journeyService;
        this.trainService = trainService;
        this.routeService = routeService;
        this.scheduleService = scheduleService;
    }

    public void start() {
        System.out.println("=== TRAIN TICKETING SYSTEM ===");
        boolean running = true;
        while (running) {
            System.out.println("\n1. Customer portal");
            System.out.println("2. Admin portal");
            System.out.println("0. Exit");
            System.out.print("> ");
            switch (read()) {
                case "1" -> customerMenu();
                case "2" -> adminLogin();
                case "0" -> running = false;
                default  -> System.out.println("Invalid option.");
            }
        }
    }


    private void customerMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- CUSTOMER PORTAL --");
            System.out.println("1. Find journeys");
            System.out.println("2. Book tickets");
            System.out.println("3. View schedules");
            System.out.println("0. Back");
            System.out.print("> ");
            switch (read()) {
                case "1" -> findJourneys();
                case "2" -> bookTickets();
                case "3" -> printSchedules();
                case "0" -> back = true;
                default  -> System.out.println("Invalid option.");
            }
        }
    }

    private void findJourneys() {
        System.out.print("From: "); String from = read();
        System.out.print("To  : "); String to = read();
        try {
            List<Journey> journeys = journeyService.findJourneys(from, to);
            System.out.println("\nFound " + journeys.size() + " journey(s):");
            for (int i = 0; i < journeys.size(); i++) {
                System.out.println("\n[" + (i + 1) + "] " + journeys.get(i));
            }
        } catch (AppException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void bookTickets() {
        printSchedules();
        System.out.print("\nSchedule ID: "); String scheduleId = read();
        System.out.print("Your name  : "); String name = read();
        System.out.print("Your email : "); String email = read();
        System.out.print("Tickets    : "); int tickets = readInt();
        try {
            Booking b = bookingService.book(scheduleId, name, email, tickets);
            System.out.println("Booking confirmed! Ref#" + b.getId());
        } catch (AppException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void printSchedules() {
        System.out.printf("%n%-10s %-24s %-22s %-8s %-8s %-12s%n",
                "ID", "Train", "Route", "Dep", "Arr", "Seats left");
        System.out.println("-".repeat(88));
        for (Schedule s : scheduleService.getAll()) {
            int left = bookingService.getAvailableSeats(s.getId());
            System.out.printf("%-10s %-24s %-22s %-8s %-8s %-12d%n",
                    s.getId(), s.getTrain().getName(), s.getRoute().getName(),
                    s.getDepartureTime(), s.getArrivalTime(), left);
        }
    }


    private void adminLogin() {
        System.out.print("Password: ");
        if (!ADMIN_PASSWORD.equals(read())) { System.out.println("Wrong password."); return; }
        adminMenu();
    }

    private void adminMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- ADMIN PORTAL --");
            System.out.println("1. Manage trains");
            System.out.println("2. Manage routes & stations");
            System.out.println("3. Manage schedules");
            System.out.println("4. View bookings");
            System.out.println("5. Report delay");
            System.out.println("0. Back");
            System.out.print("> ");
            switch (read()) {
                case "1" -> trainsMenu();
                case "2" -> routesMenu();
                case "3" -> schedulesMenu();
                case "4" -> bookingsMenu();
                case "5" -> reportDelay();
                case "0" -> back = true;
                default  -> System.out.println("Invalid option.");
            }
        }
    }


    private void trainsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- TRAINS --");
            System.out.println("1. List  2. Add  3. Update  4. Remove  0. Back");
            System.out.print("> ");
            switch (read()) {
                case "1" -> trainService.getAll().forEach(System.out::println);
                case "2" -> {
                    System.out.print("ID: "); String id = read();
                    System.out.print("Name: "); String name = read();
                    System.out.print("Seats: "); int seats = readInt();
                    try { System.out.println("Added: " + trainService.add(id, name, seats)); }
                    catch (AppException e) { System.out.println("Error: " + e.getMessage()); }
                }
                case "3" -> {
                    System.out.print("ID: "); String id = read();
                    System.out.print("New name: "); String name = read();
                    System.out.print("New seats: "); int seats = readInt();
                    try { System.out.println("Updated: " + trainService.update(id, name, seats)); }
                    catch (AppException e) { System.out.println("Error: " + e.getMessage()); }
                }
                case "4" -> {
                    System.out.print("ID: "); String id = read();
                    try { trainService.remove(id); System.out.println("Removed."); }
                    catch (AppException e) { System.out.println("Error: " + e.getMessage()); }
                }
                case "0" -> back = true;
            }
        }
    }


    private void routesMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- ROUTES & STATIONS --");
            System.out.println("1. List routes  2. Add route  3. Remove route");
            System.out.println("4. Add station to route  5. Remove station from route");
            System.out.println("6. List stations  7. Add station  0. Back");
            System.out.print("> ");
            switch (read()) {
                case "1" -> routeService.getAllRoutes().forEach(r -> {
                    System.out.println(r.getId() + " | " + r.getName());
                    r.getStations().forEach(s -> System.out.println("   -> " + s));
                });
                case "2" -> {
                    System.out.print("ID: "); String id = read();
                    System.out.print("Name: "); String name = read();
                    try { System.out.println("Added: " + routeService.addRoute(id, name)); }
                    catch (AppException e) { System.out.println("Error: " + e.getMessage()); }
                }
                case "3" -> {
                    System.out.print("Route ID: "); String id = read();
                    try { routeService.removeRoute(id); System.out.println("Removed."); }
                    catch (AppException e) { System.out.println("Error: " + e.getMessage()); }
                }
                case "4" -> {
                    System.out.print("Route ID: "); String rId = read();
                    System.out.print("Station ID: "); String sId = read();
                    try { routeService.addStationToRoute(rId, sId); System.out.println("Done."); }
                    catch (AppException e) { System.out.println("Error: " + e.getMessage()); }
                }
                case "5" -> {
                    System.out.print("Route ID: "); String rId = read();
                    System.out.print("Station ID: "); String sId = read();
                    try { routeService.removeStationFromRoute(rId, sId); System.out.println("Done."); }
                    catch (AppException e) { System.out.println("Error: " + e.getMessage()); }
                }
                case "6" -> routeService.getAllStations().forEach(System.out::println);
                case "7" -> {
                    System.out.print("ID: "); String id = read();
                    System.out.print("Name: "); String name = read();
                    System.out.print("City: "); String city = read();
                    try { System.out.println("Added: " + routeService.addStation(id, name, city)); }
                    catch (AppException e) { System.out.println("Error: " + e.getMessage()); }
                }
                case "0" -> back = true;
            }
        }
    }


    private void schedulesMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- SCHEDULES --");
            System.out.println("1. List  2. Add  3. Update times  4. Remove  0. Back");
            System.out.print("> ");
            switch (read()) {
                case "1" -> printSchedules();
                case "2" -> {
                    System.out.print("ID: "); String id = read();
                    System.out.print("Train ID: "); String tId = read();
                    System.out.print("Route ID: "); String rId = read();
                    System.out.print("Departure (HH:MM): "); LocalTime dep = readTime();
                    System.out.print("Arrival   (HH:MM): "); LocalTime arr = readTime();
                    try { System.out.println("Added: " + scheduleService.add(id, tId, rId, dep, arr)); }
                    catch (AppException e) { System.out.println("Error: " + e.getMessage()); }
                }
                case "3" -> {
                    System.out.print("ID: "); String id = read();
                    System.out.print("New departure (HH:MM): "); LocalTime dep = readTime();
                    System.out.print("New arrival   (HH:MM): "); LocalTime arr = readTime();
                    try { System.out.println("Updated: " + scheduleService.updateTimes(id, dep, arr)); }
                    catch (AppException e) { System.out.println("Error: " + e.getMessage()); }
                }
                case "4" -> {
                    System.out.print("ID: "); String id = read();
                    try { scheduleService.remove(id); System.out.println("Removed."); }
                    catch (AppException e) { System.out.println("Error: " + e.getMessage()); }
                }
                case "0" -> back = true;
            }
        }
    }


    private void bookingsMenu() {
        System.out.println("1. All bookings  2. By train");
        System.out.print("> ");
        switch (read()) {
            case "1" -> printBookings(bookingService.getAllBookings());
            case "2" -> {
                System.out.print("Train ID: "); String id = read();
                try { printBookings(bookingService.getBookingsForTrain(id)); }
                catch (AppException e) { System.out.println("Error: " + e.getMessage()); }
            }
        }
    }

    private void printBookings(List<Booking> bookings) {
        if (bookings.isEmpty()) { System.out.println("No bookings found."); return; }
        System.out.printf("%-10s %-20s %-26s %-10s %-8s %-10s%n",
                "Ref#", "Customer", "Train", "Schedule", "Tickets", "Status");
        System.out.println("-".repeat(88));
        bookings.forEach(b -> System.out.printf("%-10s %-20s %-26s %-10s %-8d %-10s%n",
                b.getId(), b.getCustomerName(), b.getSchedule().getTrain().getName(),
                b.getSchedule().getId(), b.getNumberOfTickets(), b.getStatus()));
    }

    private void reportDelay() {
        System.out.print("Schedule ID: "); String id = read();
        System.out.print("Delay (min): "); int minutes = readInt();
        try { bookingService.reportDelay(id, minutes); }
        catch (AppException e) { System.out.println("Error: " + e.getMessage()); }
    }


    private String read() { return scanner.nextLine().trim(); }

    private int readInt() {
        try { return Integer.parseInt(read()); }
        catch (NumberFormatException e) { return 0; }
    }

    private LocalTime readTime() {
        while (true) {
            try { return LocalTime.parse(read()); }
            catch (DateTimeParseException e) { System.out.print("Use HH:MM format: "); }
        }
    }
}
