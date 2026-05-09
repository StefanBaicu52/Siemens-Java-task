package com.trainticket;

import com.trainticket.domain.*;
import com.trainticket.exception.NotFoundException;
import com.trainticket.exception.OverbookingException;
import com.trainticket.repository.*;
import com.trainticket.service.BookingService;
import com.trainticket.service.EmailService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class BookingServiceTest {

    private BookingService bookingService;

    @BeforeEach
    void setUp() {
        TrainRepository trainRepo       = new TrainRepository();
        ScheduleRepository scheduleRepo = new ScheduleRepository();
        BookingRepository bookingRepo   = new BookingRepository();

        Train train   = new Train("T1", "Express", 5);
        Station from  = new Station("A", "Alpha", "CityA");
        Station to    = new Station("B", "Beta", "CityB");
        Route route   = new Route("R1", "Alpha-Beta");
        route.addStation(from);
        route.addStation(to);
        Schedule schedule = new Schedule("SCH1", train, route, LocalTime.of(8, 0), LocalTime.of(9, 0));

        trainRepo.save(train);
        scheduleRepo.save(schedule);

        bookingService = new BookingService(bookingRepo, scheduleRepo, trainRepo, new EmailService());
    }

    @Test
    void successfulBookingReducesAvailableSeats() {
        bookingService.book("SCH1", "Alice", "alice@test.com", 3);
        assertEquals(2, bookingService.getAvailableSeats("SCH1"));
    }

    @Test
    void overbookingThrowsException() {
        bookingService.book("SCH1", "Alice", "alice@test.com", 4);
        assertThrows(OverbookingException.class,
                () -> bookingService.book("SCH1", "Bob", "bob@test.com", 3));
    }

    @Test
    void bookingUnknownScheduleThrows() {
        assertThrows(NotFoundException.class,
                () -> bookingService.book("GHOST", "Alice", "a@b.com", 1));
    }

    @Test
    void multipleBookingsAccumulate() {
        bookingService.book("SCH1", "Alice", "alice@test.com", 2);
        bookingService.book("SCH1", "Bob", "bob@test.com", 2);
        assertEquals(1, bookingService.getAvailableSeats("SCH1"));
    }
}
