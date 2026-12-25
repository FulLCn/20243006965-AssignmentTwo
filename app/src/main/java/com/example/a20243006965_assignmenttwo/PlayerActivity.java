package com.example.a20243006965_assignmenttwo;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * Player screen of the Whack-a-Mole app (Appendix D, UML Class Diagram).
 * <p>
 * The screen receives the score of the finished game from {@link GameActivity}, shows
 * it, and asks the player for a name and an avatar colour. Submitting adds the score
 * to the shared {@link Leaderboard} and opens {@link LeaderboardActivity}.
 */
public class PlayerActivity extends AppCompatActivity {

    /** Intent extra that carries the score of the finished game. */
    public static final String EXTRA_SCORE = "extra_score";

    /** Label that shows the score of the finished game, for example "Score: 2". */
    private TextView tv_playerscore;

    /** Field where the player types a name. */
    private EditText et_playername;

    /** Radio buttons that choose the avatar colour. */
    private RadioGroup rg_avatar;

    /** Score reached in the game that just finished. */
    private int finalScore;

    /** The single leaderboard of the app; the submitted player is added to it. */
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        leaderboardInstance = Leaderboard.getInstance();

        // The score comes from the game screen; 0 is used if the screen was opened some other way.
        finalScore = getIntent().getIntExtra(EXTRA_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));
    }

    /**
     * Handles the "Submit" button: checks the name and the avatar colour, adds the
     * score to the leaderboard and opens the leaderboard screen.
     *
     * @param view the button that was clicked
     */
    public void onclickSubmit(View view) {
        String playerName = et_playername.getText().toString().trim();
        if (playerName.isEmpty()) {
            Toast.makeText(this, R.string.error_name_required, Toast.LENGTH_SHORT).show();
            return;
        }

        int avatarResource = avatarResourceForSelection();
        if (avatarResource == 0) {
            Toast.makeText(this, R.string.error_avatar_required, Toast.LENGTH_SHORT).show();
            return;
        }

        Drawable avatar = ContextCompat.getDrawable(this, avatarResource);
        Player player = new Player(playerName, avatar, finalScore);
        leaderboardInstance.updateLeaderboard(player);

        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }

    /**
     * Maps the checked radio button to the avatar image of that colour.
     *
     * @return the avatar drawable resource, or 0 when no colour is selected
     */
    private int avatarResourceForSelection() {
        int checkedId = rg_avatar.getCheckedRadioButtonId();
        if (checkedId == R.id.rb_grey) {
            return R.drawable.img_grey_mole;
        } else if (checkedId == R.id.rb_blue) {
            return R.drawable.img_blue_mole;
        } else if (checkedId == R.id.rb_orange) {
            return R.drawable.img_orange_mole;
        } else if (checkedId == R.id.rb_green) {
            return R.drawable.img_green_mole;
        } else if (checkedId == R.id.rb_purple) {
            return R.drawable.img_purple_mole;
        } else if (checkedId == R.id.rb_pink) {
            return R.drawable.img_pink_mole;
        }
        return 0;
    }
}
