package com.example.soccer.modules.teams.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CardDto implements Serializable {

    private Long cardId;

    @JsonAlias({"time"})
    private String time;

    @JsonAlias({"homeFault"})
    private String homeFault;

    @JsonAlias({"card"})
    private String card;

    @JsonAlias({"awayFault"})
    private String awayFault;

    @JsonAlias({"info"})
    private String info;

    @JsonAlias({"homePlayerId"})
    private String homePlayerId;

    @JsonAlias({"awayPlayerId"})
    private String awayPlayerId;

    @JsonAlias({"infoTime"})
    private String infoTime;
}
