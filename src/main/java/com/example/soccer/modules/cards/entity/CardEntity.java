package com.example.soccer.modules.teams.entity;

import com.example.soccer.modules.leagues.entity.LeagueEntity;
import com.example.soccer.shared.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cards")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CardEntity  extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cardId;

    @Column(name = "time")
    private String time;

    @Column(name = "home_fault")
    private String homeFault;

    @Column(name = "card")
    private String card;

    @Column(name = "away_fault")
    private String awayFault;

    @Column(name = "info")
    private String info;

    @Column(name = "home_player_id")
    private String homePlayerId;

    @Column(name = "away_player_id")
    private String awayPlayerId;

    @Column(name = "info_time")
    private String infoTime;

}
