package com.example.a20243006965_assignmenttwo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * The five best scores of the app (Appendix D, UML Class Diagram).
 * <p>
 * Only one leaderboard exists, so the class is a singleton: {@link PlayerActivity}
 * adds the score of the finished game and {@link LeaderboardActivity} reads the list.
 */
public class Leaderboard {

    /** The single instance, created the first time {@link #getInstance()} is called. */
    private static Leaderboard leaderboardInstance;

    /** Players in the leaderboard, best score first. */
    private ArrayList<Player> leaderboard;

    /** Maximum number of scores the leaderboard keeps. */
    private static final int MAX_LEADERBOARD_SIZE = 5;

    /**
     * Creates an empty leaderboard. Use {@link #getInstance()} instead of calling this
     * constructor directly, so that every screen shares the same list.
     */
    public Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    /**
     * Returns the single leaderboard of the app.
     *
     * @return the shared Leaderboard instance
     */
    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a player's score, sorts the list from the highest score to the lowest and
     * drops the lowest score once the list is longer than {@link #MAX_LEADERBOARD_SIZE}.
     *
     * @param newPlayer the player to add
     */
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);

        // Collections.sort is stable, so players with the same score keep the order
        // in which they finished their games.
        Collections.sort(leaderboard, new Comparator<Player>() {
            @Override
            public int compare(Player first, Player second) {
                return Integer.compare(second.getPlayerScore(), first.getPlayerScore());
            }
        });

        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    /**
     * Returns the players in the leaderboard.
     *
     * @return the players, best score first; the list holds at most five entries
     */
    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}

