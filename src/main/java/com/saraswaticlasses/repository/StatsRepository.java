package com.saraswaticlasses.repository;

import com.saraswaticlasses.model.Stats;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatsRepository
extends JpaRepository<Stats, Integer> {
}