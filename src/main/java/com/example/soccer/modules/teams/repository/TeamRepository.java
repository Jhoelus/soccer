package com.example.soccer.modules.teams.repository;

import com.example.soccer.modules.teams.entity.TeamEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepository extends JpaRepository<TeamEntity, Long> {
}
