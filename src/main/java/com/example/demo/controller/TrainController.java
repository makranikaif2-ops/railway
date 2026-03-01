package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Train;
import com.example.demo.service.TrainService;

@Controller
public class TrainController {

    private final TrainService trainService;

    public TrainController(TrainService trainService) {
        this.trainService = trainService;
    }

    @GetMapping("/search")
    public String showTrains(
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            Model model
    ) {

        // If user opens /search directly
        if (from == null || to == null) {
            model.addAttribute("trains", List.of());
            return "search";
        }

        List<Train> trains = trainService.searchTrains(from, to);

        model.addAttribute("trains", trains);
        model.addAttribute("from", from);
        model.addAttribute("to", to);

        return "search";
    }
}
