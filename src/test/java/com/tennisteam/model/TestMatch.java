package com.tennisteam.model;

import com.tennisteam.model.Match;



import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.LocalDate;
import java.util.stream.Stream;


public class TestMatch {

    static final LocalDate date = LocalDate.of(2025, 10, 21);
    static final String teamA = "teamA";
    static final String teamB = "teamB";
    static final String playerA = "playerA";
    static final String playerB = "playerB";
    static final String scoreAWinsOnce = "4-2 3-6";
    static final String scoreBLosesOnce = "2-4 6-3";
    static final String scoreALosesOnce = "2-4";
    static final String scoreBWinsOnce = "4-2";

    /**
     * Testing the Constructor.
     * Basic data validation. None of the params should be null. Score could be empty at first
     * maybe? But this is a string, so I'm not sure what it was supposed to contain
     */
    @Test
    void constructorParamsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Match(null, "teamA", "teamB", "playerA", "playerB", "scoreA", "scoreB");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Match(LocalDate.of(2025, 10, 21), null, "teamB", "playerA", "playerB", "scoreA", "scoreB");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Match(LocalDate.of(2025, 10, 21), "teamA", null, "playerA", "playerB", "scoreA", "scoreB");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Match(LocalDate.of(2025, 10, 21), "teamA", null, "playerA", "playerB", "scoreA", "scoreB");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Match(LocalDate.of(2025, 10, 21), "teamA", "teamB", null, "playerB", "scoreA", "scoreB");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Match(LocalDate.of(2025, 10, 21), "teamA", "teamB", "playerA", null, "scoreA", "scoreB");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Match(LocalDate.of(2025, 10, 21), "teamA", "teamB", "playerA", "playerB", null, "scoreB");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Match(LocalDate.of(2025, 10, 21), "teamA", "teamB", "playerA", "playerB", "scoreA", null);
        });
    }

    @ParameterizedTest
    @MethodSource("generator")
    void testNullValues(LocalDate date, String teamA, String teamB, String playerA, String playerB, String scoreA, String scoreB) {
        assertThrows(IllegalArgumentException.class, () -> {
            new Match(date, teamA, teamB, playerA, playerB, scoreA, scoreB);
        });
    }
    private static Stream<Arguments> generator() {
        return Stream.of(
                Arguments.of(null, teamA, teamB, playerA, playerB, scoreALosesOnce, scoreBWinsOnce),
                Arguments.of(date, null, teamB, playerA, playerB, scoreALosesOnce, scoreBWinsOnce),
                Arguments.of(date, teamA, null, playerA, playerB, scoreALosesOnce, scoreBWinsOnce),
                Arguments.of(date, teamA, teamB, null, playerB, scoreALosesOnce, scoreBWinsOnce),
                Arguments.of(date, teamA, teamB, playerA, null, scoreALosesOnce, scoreBWinsOnce),
                Arguments.of(date, teamA, teamB, playerA, playerB, null, scoreBWinsOnce),
                Arguments.of(date, teamA, teamB, playerA, playerB, scoreALosesOnce, null)
        );
    }

    @Test
    void teamsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Match(LocalDate.of(2025, 10, 21), "", "teamB", "playerA", "playerB", "scoreA", "scoreB");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Match(LocalDate.of(2025, 10, 21), "teamA", "", "playerA", "playerB", "scoreA", "scoreB");
        });
    }

    @Test
    void playersEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Match(LocalDate.of(2025, 10, 21), "teamA", "teamB", "", "playerB", "scoreA", "scoreB");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Match(LocalDate.of(2025, 10, 21), "teamA", "teamB", "playerA", "", "scoreA", "scoreB");
        });
    }

    @Test
    void gettersReturnCorrect() {
        LocalDate date = LocalDate.of(2025, 10, 21);
        String teamA = "teamA";
        String teamB = "teamB";
        String playerA = "playerA";
        String playerB = "playerB";
        String scoreA = "scoreA";
        String scoreB = "scoreB";
        Match m = new Match(date, teamA, teamB, playerA, playerB, scoreA, scoreB);
        assertEquals(m.getDate(), date);
        assertEquals(m.getTeamA(), teamA);
        assertEquals(m.getTeamB(), teamB);
        assertEquals(m.getPlayerA(), playerA);
        assertEquals(m.getPlayerB(), playerB);
        assertEquals(m.getScoreA(), scoreA);
        assertEquals(m.getScoreB(), scoreB);
    }


}
