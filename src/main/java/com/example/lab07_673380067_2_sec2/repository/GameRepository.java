package com.example.lab07_673380067_2_sec2.repository;

import com.example.lab07_673380067_2_sec2.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {
}