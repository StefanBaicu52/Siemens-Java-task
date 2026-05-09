package com.trainticket.service;

import com.trainticket.domain.Booking;
import com.trainticket.domain.Schedule;
import com.trainticket.domain.Train;
import com.trainticket.exception.NotFoundException;
import com.trainticket.exception.OverbookingException;
import com.trainticket.repository.BookingRepository;
import com.trainticket.repository.ScheduleRepository;
import com.trainticket.repository.TrainRepository;

import java.util.List;

public class BookingService {

    private final BookingRepository bookingRepo;
    private final ScheduleRepository scheduleRepo;
    private final TrainRepository trainRepo;
    private final EmailService emailService;

    public BookingService(BookingRepository bookingRepo, ScheduleRepository scheduleRepo,
                          TrainRepository trainRepo, EmailService emailService) {
        this.bookingRepo = bookingRepo;
        this.scheduleRepo = scheduleRepo;
        this.trainRepo = trainRepo;
        this.emailService = emailService;
    }

    public Booking book(String scheduleId, String customerName, String customerEmail, int tickets) {
        Schedule schedule = scheduleRepo.findById(scheduleId)
                .orElseThrow(() -> new NotFoundException("Schedule", scheduleId));

        int available = schedule.getTrain().getTotalSeats() - bookingRepo.countBookedSeats(schedule);
        if (tickets > available) throw new OverbookingException(tickets, available);

        Booking booking = new Booking(schedule, customerName, customerEmail, tickets);
        bookingRepo.save(booking);
        emailService.sendBookingConfirmation(booking);
        return booking;
    }

    public void reportDelay(String scheduleId, int delayMinutes) {
        if (delayMinutes <= 0) throw new IllegalArgumentException("Delay must be positive.");
        Schedule schedule = scheduleRepo.findById(scheduleId)
                .orElseThrow(() -> new NotFoundException("Schedule", scheduleId));

        List<Booking> affected = bookingRepo.findConfirmedBySchedule(schedule);
        for (Booking booking : affected) {
            emailService.sendDelayNotification(booking, schedule, delayMinutes);
        }
        System.out.println("Delay reported. " + affected.size() + " passenger(s) notified.");
    }

    public List<Booking> getAllBookings() { return bookingRepo.findAll(); }

    public List<Booking> getBookingsForTrain(String trainId) {
        Train train = trainRepo.findById(trainId).orElseThrow(() -> new NotFoundException("Train", trainId));
        return bookingRepo.findByTrain(train);
    }

    public int getAvailableSeats(String scheduleId) {
        Schedule schedule = scheduleRepo.findById(scheduleId)
                .orElseThrow(() -> new NotFoundException("Schedule", scheduleId));
        return schedule.getTrain().getTotalSeats() - bookingRepo.countBookedSeats(schedule);
    }
}
