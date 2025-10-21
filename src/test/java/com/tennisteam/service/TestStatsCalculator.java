package com.tennisteam.service;

import static org.junit.jupiter.api.Assertions.*;

import com.tennisteam.model.Match;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class TestStatsCalculator {

    static final LocalDate date = LocalDate.of(2025, 10, 21);
    static final String teamA = "teamA";
    static final String teamB = "teamB";
    static final String playerA = "playerA";
    static final String playerB = "playerB";
    static final String scoreAWinsOnce = "4-2";
    static final String scoreBLosesOnce = "2-4";
    static final String scoreALosesOnce = "2-4";
    static final String scoreBWinsOnce = "4-2";
    static final Match teamAWinsOnce = new Match(date, teamA, teamB, playerA, playerB, scoreAWinsOnce, scoreBLosesOnce);
    static final Match teamBWinsOnce = new Match(date, teamA, teamB, playerA, playerB, scoreALosesOnce, scoreBWinsOnce);

    @ParameterizedTest
    @MethodSource("generator")
    void calculateTeamWins(List<Match> l, int numWinsA, int numWinsB) {
        Map<String, Integer> winsByTeam = StatsCalculator.calculateTeamWins(l);
        assertEquals(winsByTeam.get(teamA), numWinsA);
        assertEquals(winsByTeam.get(teamB), numWinsB);
    }

    static Stream<Arguments> generator() {
        return Stream.of(
                Arguments.of(List.of(TestStatsCalculator.teamAWinsOnce), 1, 0)
        );
    }

    @Test
    void test() {
        Map<String, Integer> winsByTeam = StatsCalculator.calculateTeamWins(List.of(teamAWinsOnce));
        assertEquals(winsByTeam.get(teamA), 1);
    }
}
