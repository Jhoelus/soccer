package com.example.soccer.modules.teams.entity;

import com.example.soccer.modules.leagues.entity.LeagueEntity;
import com.example.soccer.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "teams")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeamEntity  extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "team_id")
    private Long teamId;

    @Column(name = "team_key", nullable = false, unique = true)
    private String teamKey;

    @Column(name = "team_name", nullable = false)
    private String teamName;

    @Column(name = "team_logo")
    private String teamLogo;

    @ManyToOne
    @JoinColumn(name = "league_id")
    private LeagueEntity league;

}
