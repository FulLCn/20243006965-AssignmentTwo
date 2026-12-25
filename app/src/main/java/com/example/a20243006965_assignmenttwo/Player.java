package com.example.a20243006965_assignmenttwo;

import android.graphics.drawable.Drawable;

/**
 * One entry of the leaderboard: the name, avatar and score of a finished game
 * (Appendix D, UML Class Diagram).
 */
public class Player {

    /** Name the player typed on the player screen. */
    private String playerName;

    /** Avatar the player picked on the player screen. */
    private Drawable playerAvatar;

    /** Score reached in the game that just finished. */
    private int playerScore;

    /**
     * Creates a leaderboard entry.
     *
     * @param name   the player's name
     * @param avatar the avatar the player picked
     * @param score  the score of the finished game
     */
    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    /**
     * Returns the player's name.
     *
     * @return the name
     */
    public String getPlayerName() {
        return playerName;
    }

    /**
     * Returns the avatar the player picked.
     *
     * @return the avatar drawable
     */
    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    /**
     * Returns the player's score.
     *
     * @return the score of the finished game
     */
    public int getPlayerScore() {
        return playerScore;
    }
}
