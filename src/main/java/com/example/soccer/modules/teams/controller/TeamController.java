package com.example.soccer.modules.teams.controller;

import com.example.soccer.modules.teams.dto.TeamDto;
import com.example.soccer.modules.teams.service.TeamService;
import com.example.soccer.shared.util.LeagueEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @PostMapping("/load")
    public ResponseEntity<List<TeamDto>> load(@RequestParam(value = "league") LeagueEnum league) {
        return new ResponseEntity<>(teamService.loadTeams(league), HttpStatus.CREATED);
    }
}
