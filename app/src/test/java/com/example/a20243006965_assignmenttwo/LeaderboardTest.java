package com.example.a20243006965_assignmenttwo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

import org.junit.Test;

import java.util.ArrayList;

/**
 * Unit tests for {@link Leaderboard}: the part of the game play that does not need
 * an Android device. The avatar is left null because the tests only look at names
 * and scores.
 */
public class LeaderboardTest {

    /** Returns the scores of the leaderboard in order, as a plain array. */
    private int[] scoresOf(Leaderboard leaderboard) {
        ArrayList<Player> players = leaderboard.getLeaderboard();
        int[] scores = new int[players.size()];
        for (int i = 0; i < players.size(); i++) {
            scores[i] = players.get(i).getPlayerScore();
        }
        return scores;
    }

    @Test
    public void firstScoreIsStored() {
        Leaderboard leaderboard = new Leaderboard();

        leaderboard.updateLeaderboard(new Player("Judy", null, 12));

        assertEquals(1, leaderboard.getLeaderboard().size());
        assertEquals("Judy", leaderboard.getLeaderboard().get(0).getPlayerName());
        assertEquals(12, leaderboard.getLeaderboard().get(0).getPlayerScore());
    }

    @Test
    public void scoresAreSortedFromHighestToLowest() {
        Leaderboard leaderboard = new Leaderboard();

        leaderboard.updateLeaderboard(new Player("Judy", null, 3));
        leaderboard.updateLeaderboard(new Player("Mahmoor", null, 9));
        leaderboard.updateLeaderboard(new Player("Sam", null, 5));

        assertEquals(3, scoresOf(leaderboard).length);
        assertEquals(9, scoresOf(leaderboard)[0]);
        assertEquals(5, scoresOf(leaderboard)[1]);
        assertEquals(3, scoresOf(leaderboard)[2]);
    }

    @Test
    public void onlyTheFiveBestScoresAreKept() {
        Leaderboard leaderboard = new Leaderboard();

        leaderboard.updateLeaderboard(new Player("Player 1", null, 1));
        leaderboard.updateLeaderboard(new Player("Player 2", null, 2));
        leaderboard.updateLeaderboard(new Player("Player 3", null, 3));
        leaderboard.updateLeaderboard(new Player("Player 4", null, 4));
        leaderboard.updateLeaderboard(new Player("Player 5", null, 5));
        leaderboard.updateLeaderboard(new Player("Player 6", null, 6));

        assertEquals(5, leaderboard.getLeaderboard().size());
        assertEquals("Player 6", leaderboard.getLeaderboard().get(0).getPlayerName());
        // The lowest score, 1, has been dropped.
        assertEquals(2, scoresOf(leaderboard)[4]);
    }

    @Test
    public void aLowScoreIsDroppedWhenTheLeaderboardIsFull() {
        Leaderboard leaderboard = new Leaderboard();

        leaderboard.updateLeaderboard(new Player("Player 1", null, 10));
        leaderboard.updateLeaderboard(new Player("Player 2", null, 20));
        leaderboard.updateLeaderboard(new Player("Player 3", null, 30));
        leaderboard.updateLeaderboard(new Player("Player 4", null, 40));
        leaderboard.updateLeaderboard(new Player("Player 5", null, 50));
        leaderboard.updateLeaderboard(new Player("Player 6", null, 1));

        assertEquals(5, leaderboard.getLeaderboard().size());
        assertEquals(50, scoresOf(leaderboard)[0]);
        assertEquals(10, scoresOf(leaderboard)[4]);
    }

    @Test
    public void equalScoresKeepTheOrderTheyWereAdded() {
        Leaderboard leaderboard = new Leaderboard();

        leaderboard.updateLeaderboard(new Player("First", null, 7));
        leaderboard.updateLeaderboard(new Player("Second", null, 7));

        assertEquals("First", leaderboard.getLeaderboard().get(0).getPlayerName());
        assertEquals("Second", leaderboard.getLeaderboard().get(1).getPlayerName());
    }

    @Test
    public void getInstanceAlwaysReturnsTheSameLeaderboard() {
        assertSame(Leaderboard.getInstance(), Leaderboard.getInstance());
    }
}
