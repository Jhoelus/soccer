package com.example.soccer.shared.util;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum LeagueEnum {

    LIGA_MX("78","235","LIGA MX");

    private final String countryId;
    private final String leagueKey;
    private final String name;
}
