package com.example.soccer.modules.leagues.entity;

import com.example.soccer.modules.teams.entity.TeamEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "leagues")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeagueEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "league_id")
    private Long leagueId;

    @Column(name = "league_key", nullable = false, unique = true)
    private String leagueKey;

    @Column(name = "league_name", nullable = false, unique = true)
    private String leagueName;

    @Column(name = "league_logo", nullable = false, unique = true)
    private String leagueLogo;

    @OneToMany(mappedBy = "league")
    private List<TeamEntity> teams;

}
