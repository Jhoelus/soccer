package com.example.soccer.modules.teams.service;

import com.example.soccer.modules.teams.dto.TeamDto;
import com.example.soccer.shared.util.LeagueEnum;

import java.util.List;

public interface TeamService {
    List<TeamDto> loadTeams(LeagueEnum legueEnum);
}
