package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Train;

public interface TrainRepository extends JpaRepository<Train, Long> {

    // AUTO-GENERATED QUERY by Spring Data JPA
    List<Train> findBySourceAndDestination(String source, String destination);
}
