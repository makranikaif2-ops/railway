package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.Train;

public interface TrainService {

    List<Train> searchTrains(String from, String to);
}
