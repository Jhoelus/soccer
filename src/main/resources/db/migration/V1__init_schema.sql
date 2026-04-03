CREATE TABLE leagues (
    league_id SERIAL PRIMARY KEY,
    league_key VARCHAR(50) NOT NULL UNIQUE,
    league_name VARCHAR(100) NOT NULL,
    league_logo VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE teams (
    team_id SERIAL PRIMARY KEY,
    team_key VARCHAR(50) NOT NULL UNIQUE,
    team_name VARCHAR(100) NOT NULL,
    team_logo VARCHAR(255),
    league_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_teams_league FOREIGN KEY (league_id)
            REFERENCES leagues(league_id)
            ON DELETE SET NULL
            ON UPDATE CASCADE
);

INSERT INTO leagues (league_key, league_name, league_logo)
VALUES ('78', 'Liga MX', 'https://upload.wikimedia.org/wikipedia/commons/2/22/Liga_MX_logo.svg');