package com.example.a20243006965_assignmenttwo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Game screen of the Whack-a-Mole app (Appendix D, UML Class Diagram).
 * <p>
 * The activity only inflates the layout and collects the nine hole images; all game
 * play lives in {@link GameLogic}. The screen is declared with
 * {@code android:noHistory="true"}, so pressing Back returns to {@link MainActivity}
 * and the game loop is stopped in {@link #onDestroy()}.
 */
public class GameActivity extends AppCompatActivity {

    /** Game play controller of this screen. */
    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // The nine holes in grid order: hole 0 is the top left, hole 8 the bottom right.
        ArrayList<ImageView> moleViews = new ArrayList<>();
        moleViews.add(findViewById(R.id.iv_without_mole_01));
        moleViews.add(findViewById(R.id.iv_without_mole_02));
        moleViews.add(findViewById(R.id.iv_without_mole_03));
        moleViews.add(findViewById(R.id.iv_without_mole_04));
        moleViews.add(findViewById(R.id.iv_without_mole_05));
        moleViews.add(findViewById(R.id.iv_without_mole_06));
        moleViews.add(findViewById(R.id.iv_without_mole_07));
        moleViews.add(findViewById(R.id.iv_without_mole_08));
        moleViews.add(findViewById(R.id.iv_without_mole_09));

        TextView scoreTextView = findViewById(R.id.tv_score_text);
        TextView timerTextView = findViewById(R.id.tv_timer_text);

        gameLogic = new GameLogic(this, moleViews, scoreTextView, timerTextView);
        gameLogic.startGame();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Stop the countdown and the mole loop when the screen closes, so that no
        // callback fires after the activity has gone.
        if (gameLogic != null) {
            gameLogic.stopGame();
        }
    }
}
