package com.example.soccer.clients;

import com.example.soccer.modules.teams.dto.TeamDto;
import com.example.soccer.shared.dto.SportApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(
        name = "sports-api-client",
        url = "${soccer-api.sportsapi.url}"
)
public interface SportsApiClient {

    @GetMapping("/")
    SportApiResponse<List<TeamDto>> getTeams(
            @RequestParam("met") String method,
            @RequestParam("leagueId") String leagueId,
            @RequestParam("APIkey") String apiKey
    );

}
