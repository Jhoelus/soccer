package com.example.soccer.modules.teams.entity;

import com.example.soccer.modules.leagues.entity.LeagueEntity;
import com.example.soccer.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "goals")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GoalEntity  extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long goalId;

    @Column(name = "time")
    private String time;

    @Column(name = "home_scorer")
    private String homeScorer;

    @Column(name = "home_scorer_id")
    private String homeScorerId;

    @Column(name = "home_assist")
    private String homeAssist;

    @Column(name = "home_assist_id")
    private String homeAssistId;

    @Column(name = "score")
    private String score;

    @Column(name = "away_scorer")
    private String awayScorer;

    @Column(name = "away_scorer_id")
    private String awayScorerId;

    @Column(name = "away_assist")
    private String awayAssist;

    @Column(name = "away_assist_id")
    private String awayAssistId;

    @Column(name = "info")
    private String info;

    @Column(name = "info_time")
    private String infoTime;

}
