package com.example.soccer.modules.teams.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TeamDto implements Serializable {

    private Long teamId;

    @JsonAlias({"team_key"})
    private long teamKey;

    @JsonAlias({"team_name"})
    private String teamName;

    @JsonAlias({"team_logo"})
    private String teamLogo;
}
