package com.example.soccer.modules.leagues.repository;

import com.example.soccer.modules.leagues.entity.LeagueEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LeagueRepository extends JpaRepository<LeagueEntity, Long> {
    Optional<LeagueEntity> findByLeagueKey(String leagueKey);
}
