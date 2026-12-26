package com.example.demo.repository;

import com.example.demo.entites.Anime;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnimeRepository extends JpaRepository<Anime, Integer> {


}
