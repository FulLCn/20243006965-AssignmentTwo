package com.example.a20243006965_assignmenttwo;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Leaderboard screen of the Whack-a-Mole app (Appendix D, UML Class Diagram).
 * <p>
 * Reads the shared {@link Leaderboard} and fills the five rows of the layout: avatar,
 * "&lt;name&gt; scored:" and the score. Rows without a player are hidden, so the
 * screen looks correct before five games have been played.
 */
public class LeaderboardActivity extends AppCompatActivity {

    /** Number of rows in activity_leaderboard.xml. */
    private static final int ROW_COUNT = 5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();

        // The five rows are identical in XML and only differ in the number at the end of
        // their ids, so the views are looked up once and then filled in a loop.
        int[] rowIds = {
                R.id.ll_leaderboard_row1, R.id.ll_leaderboard_row2, R.id.ll_leaderboard_row3,
                R.id.ll_leaderboard_row4, R.id.ll_leaderboard_row5};
        int[] avatarIds = {
                R.id.iv_leaderboard_avatar1, R.id.iv_leaderboard_avatar2, R.id.iv_leaderboard_avatar3,
                R.id.iv_leaderboard_avatar4, R.id.iv_leaderboard_avatar5};
        int[] nameIds = {
                R.id.tv_leaderboard_name1, R.id.tv_leaderboard_name2, R.id.tv_leaderboard_name3,
                R.id.tv_leaderboard_name4, R.id.tv_leaderboard_name5};
        int[] scoreIds = {
                R.id.tv_leaderboard_score1, R.id.tv_leaderboard_score2, R.id.tv_leaderboard_score3,
                R.id.tv_leaderboard_score4, R.id.tv_leaderboard_score5};

        for (int row = 0; row < ROW_COUNT; row++) {
            if (row < players.size()) {
                Player player = players.get(row);

                findViewById(rowIds[row]).setVisibility(View.VISIBLE);
                ((ImageView) findViewById(avatarIds[row])).setImageDrawable(player.getPlayerAvatar());
                ((TextView) findViewById(nameIds[row]))
                        .setText(getString(R.string.leaderboard_entry, player.getPlayerName()));
                ((TextView) findViewById(scoreIds[row]))
                        .setText(String.valueOf(player.getPlayerScore()));
            } else {
                findViewById(rowIds[row]).setVisibility(View.GONE);
            }
        }
    }
}

