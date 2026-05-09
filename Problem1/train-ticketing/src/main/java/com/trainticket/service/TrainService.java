package com.trainticket.service;

import com.trainticket.domain.Train;
import com.trainticket.exception.AppException;
import com.trainticket.exception.NotFoundException;
import com.trainticket.repository.TrainRepository;

import java.util.List;

public class TrainService {

    private final TrainRepository trainRepo;

    public TrainService(TrainRepository trainRepo) {
        this.trainRepo = trainRepo;
    }

    public Train add(String id, String name, int seats) {
        if (trainRepo.findById(id).isPresent())
            throw new AppException("Train with id '" + id + "' already exists.");
        Train train = new Train(id, name, seats);
        trainRepo.save(train);
        return train;
    }

    public Train getById(String id) {
        return trainRepo.findById(id).orElseThrow(() -> new NotFoundException("Train", id));
    }

    public List<Train> getAll() { return trainRepo.findAll(); }

    public Train update(String id, String name, int seats) {
        Train train = getById(id);
        train.setName(name);
        train.setTotalSeats(seats);
        return train;
    }

    public void remove(String id) {
        if (!trainRepo.deleteById(id)) throw new NotFoundException("Train", id);
    }
}
