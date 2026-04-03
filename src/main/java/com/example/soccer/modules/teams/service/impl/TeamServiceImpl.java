package com.example.soccer.modules.teams.service.impl;

import com.example.soccer.clients.SportsApiClient;
import com.example.soccer.modules.leagues.repository.LeagueRepository;
import com.example.soccer.modules.teams.dto.TeamDto;
import com.example.soccer.modules.teams.mapper.TeamMapper;
import com.example.soccer.modules.teams.repository.TeamRepository;
import com.example.soccer.modules.teams.service.TeamService;
import com.example.soccer.shared.exception.NotFoundException;
import com.example.soccer.shared.util.Constants;
import com.example.soccer.shared.util.LeagueEnum;
import io.swagger.v3.core.util.Json;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.example.soccer.shared.util.Constants.LIGUE_NOT_FOUND;

@Service
@RequiredArgsConstructor
@Log4j2
public class TeamServiceImpl implements TeamService {

    private final SportsApiClient sportsApiClient;
    private final TeamMapper teamMapper;
    private final TeamRepository teamRepository;
    private final LeagueRepository leagueRepository;

    @Value("${soccer-api.sportsapi.key}")
    private String key;

    @Override
    public List<TeamDto> loadTeams(LeagueEnum legueEnum) {
      log.info("Init process, loading teams");

      var league = leagueRepository.findByLeagueKey(legueEnum.getLeagueKey()).orElseThrow(
              () -> new NotFoundException(String.format(LIGUE_NOT_FOUND, legueEnum.getLeagueKey()))
      );

      var responseApi = sportsApiClient.getTeams(Constants.URI_MET, legueEnum.getLeagueKey(), key);
      List<TeamDto> response = new ArrayList<TeamDto>();

        if(Objects.equals(responseApi.getSuccess(), 1L) && !responseApi.getResult().isEmpty()) {
          log.info("successful data:: {} ", Json.pretty(responseApi));
          var teamEntityList = responseApi.getResult().stream().map(teamMapper::toEntity).toList();
          teamEntityList.forEach(teamEntity -> {
            teamEntity.setLeague(league);
          });

          return teamMapper.toDtoList(teamRepository.saveAll(teamEntityList));
        }

      return response;
    }
}
