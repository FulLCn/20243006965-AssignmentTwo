package com.example.a20243006965_assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Main screen of the Whack-a-Mole app (Appendix D, UML Class Diagram).
 * <p>
 * Shows the banner with the two buttons. "Play Game" opens {@link GameActivity} and
 * "Leaderboard" opens {@link LeaderboardActivity}; the buttons call the two
 * {@code onClick} methods through the {@code android:onClick} attributes in
 * {@code activity_main.xml}.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /**
     * Handles the "Play Game" button: opens the game screen.
     *
     * @param view the button that was clicked
     */
    public void onClickPlay(View view) {
        startActivity(new Intent(this, GameActivity.class));
    }

    /**
     * Handles the "Leaderboard" button: opens the leaderboard screen.
     *
     * @param view the button that was clicked
     */
    public void onClickLeaderboard(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
