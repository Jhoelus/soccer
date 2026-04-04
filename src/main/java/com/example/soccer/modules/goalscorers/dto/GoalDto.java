package com.example.soccer.modules.teams.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GoalDto implements Serializable {

    private Long goalId;

    @JsonAlias({"time"})
    private String time;

    @JsonAlias({"home_scorer"})
    private String homeScorer;

    @JsonAlias({"home_scorer_id"})
    private String homeScorerId;

    @JsonAlias({"home_assist"})
    private String homeAssist;

    @JsonAlias({"home_assist_id"})
    private String homeAssistId;

    @JsonAlias({"score"})
    private String score;

    @JsonAlias({"away_scorer"})
    private String awayScorer;

    @JsonAlias({"away_scorer_id"})
    private String awayScorerId;

    @JsonAlias({"away_assist"})
    private String awayAssist;

    @JsonAlias({"away_assist_id"})
    private String awayAssistId;

    @JsonAlias({"info"})
    private String info;

    @JsonAlias({"info_time"})
    private String infoTime;
    
}
