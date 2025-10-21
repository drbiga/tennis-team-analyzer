package com.tennisteam.model;

import java.time.LocalDate;

public class Match {
    private LocalDate date;
    private String teamA;
    private String teamB;
    private String playerA;
    private String playerB;
    private String scoreA;
    private String scoreB;

    public Match(LocalDate date, String teamA, String teamB, String playerA, String playerB, String scoreA, String scoreB) {
        if (date == null) {
            throw new IllegalArgumentException();
        }
        if (teamA == null || teamA.isEmpty()) {
            throw new IllegalArgumentException();
        }
        if (teamB == null || teamB.isEmpty()) {
            throw new IllegalArgumentException();
        }
        if (playerA == null || playerA.isEmpty()) {
            throw new IllegalArgumentException();
        }
        if (playerB == null || playerB.isEmpty()) {
            throw new IllegalArgumentException();
        }
        if (scoreA == null) {
            throw new IllegalArgumentException();
        }
        if (scoreB == null) {
            throw new IllegalArgumentException();
        }

        this.date = date;
        this.teamA = teamA;
        this.teamB = teamB;
        this.playerA = playerA;
        this.playerB = playerB;
        this.scoreA = scoreA;
        this.scoreB = scoreB;
    }

    public LocalDate getDate() { return date; }
    public String getTeamA() { return teamA; }
    public String getTeamB() { return teamB; }
    public String getPlayerA() { return playerA; }
    public String getPlayerB() { return playerB; }
    public String getScoreA() { return scoreA; }
    public String getScoreB() { return scoreB; }
}
