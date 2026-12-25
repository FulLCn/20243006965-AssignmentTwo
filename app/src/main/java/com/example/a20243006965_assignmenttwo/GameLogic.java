package com.example.a20243006965_assignmenttwo;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Game play of Whack-a-Mole (Appendix D, UML Class Diagram).
 * <p>
 * The class owns the nine {@link Mole} objects of the grid and runs the two clocks of
 * the game:
 * <ul>
 *     <li>{@link #moleRunnable}, a repeating task on a {@link Handler} that moves the
 *     mole to a random hole every {@link #MOLE_DISPLAY_TIME} milliseconds;</li>
 *     <li>{@link #gameTimer}, a {@link CountDownTimer} that lasts {@link #GAME_DURATION}
 *     milliseconds and then opens {@link PlayerActivity} with the final score.</li>
 * </ul>
 * Tapping the hole that holds the mole scores one point and hides the mole at once, so
 * a single mole can only be hit once.
 */
public class GameLogic {

    /** How long a mole stays on screen before it moves, in milliseconds. */
    private static final long MOLE_DISPLAY_TIME = 1000L;

    /** Total length of a game in milliseconds (30 seconds). */
    private static final long GAME_DURATION = 30000L;

    /** Length of one timer tick in milliseconds. */
    private static final long TIMER_TICK = 1000L;

    /** Points scored in the current game. */
    private int currentScore;

    /** Seconds left in the current game. */
    private int timeRemaining;

    /** Grid index of the hole that shows a mole, or -1 when no mole is showing. */
    private int currentMoleIndex;

    /** Handler that runs the mole loop on the main thread. */
    private Handler moleHandler;

    /** The repeating task that shows a new mole; posted from {@link #startMoleLoop()}. */
    private Runnable moleRunnable;

    /** Counts the game down to zero. */
    private CountDownTimer gameTimer;

    /** Chooses the random hole for the next mole. */
    private Random random;

    /** The nine holes of the grid, index 0 to 8. */
    private ArrayList<Mole> moles;

    /** Shows the current score, for example "Score: 2". */
    private TextView scoreTextView;

    /** Shows the time left, for example "Time: 14". */
    private TextView timerTextView;

    /** True from {@link #startGame()} until the timer finishes or the game is stopped. */
    private boolean isGameRunning;

    /** Context of the game screen; used for string resources and starting PlayerActivity. */
    private Context context;

    /**
     * Creates the game play for a screen that has already inflated its layout.
     * <p>
     * Every ImageView of {@code moleViews} becomes one {@link Mole} with a tap listener,
     * in grid order: the first view is hole 0 (top left) and the ninth is hole 8
     * (bottom right).
     *
     * @param context      context of the game screen
     * @param moleViews    the nine hole images, in grid order
     * @param scoreText    TextView that shows the score
     * @param timerText    TextView that shows the time left
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews, TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.moleHandler = new Handler(Looper.getMainLooper());
        this.random = new Random();
        this.moles = new ArrayList<>();
        this.currentMoleIndex = -1;

        for (int index = 0; index < moleViews.size(); index++) {
            final Mole mole = new Mole(index, moleViews.get(index));
            mole.getImageView().setOnClickListener(view -> onMoleTapped(mole));
            moles.add(mole);
        }
    }

    /**
     * Starts a game: resets the score and the clock, then starts the timer and the mole loop.
     */
    public void startGame() {
        currentScore = 0;
        timeRemaining = (int) (GAME_DURATION / TIMER_TICK);
        isGameRunning = true;

        updateScoreText();
        timerTextView.setText(context.getString(R.string.time_format, timeRemaining));

        startTimer();
        startMoleLoop();
    }

    /**
     * Stops the game and releases its clocks. Called when the game screen closes, for
     * example when the player presses Back in the middle of a game.
     */
    public void stopGame() {
        isGameRunning = false;
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        stopMoleLoop();
        hideMole();
    }

    /**
     * Creates and starts the 30 second countdown. Every tick updates the time label;
     * when the countdown finishes the game ends and the player screen is opened.
     */
    private void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, TIMER_TICK) {
            @Override
            public void onTick(long millisUntilFinished) {
                // Round up so that the label counts 30, 29, ... 1 instead of starting at 29.
                timeRemaining = (int) Math.ceil(millisUntilFinished / (double) TIMER_TICK);
                timerTextView.setText(context.getString(R.string.time_format, timeRemaining));
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerTextView.setText(context.getString(R.string.time_format, timeRemaining));
                endGame();
            }
        };
        gameTimer.start();
    }

    /**
     * Starts the mole loop. The first mole appears straight away; after that a new
     * mole is shown every {@link #MOLE_DISPLAY_TIME} milliseconds.
     */
    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }
                // Move the mole: remove the old one, then pick a random hole for the next one.
                hideMole();
                showMole(random.nextInt(moles.size()));
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    /**
     * Stops the mole loop, so that no further mole is shown.
     */
    private void stopMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
    }

    /**
     * Shows the mole in one hole.
     *
     * @param index grid index of the hole, 0 to 8
     */
    private void showMole(int index) {
        hideMole();
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    /**
     * Hides the mole that is currently showing, if there is one.
     */
    private void hideMole() {
        if (currentMoleIndex != -1) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    /**
     * Writes the current score into the score label.
     */
    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_format, currentScore));
    }

    /**
     * Handles a tap on one hole: a visible mole scores a point and disappears at once.
     * Taps on an empty hole, or taps after the game has ended, are ignored.
     *
     * @param mole the mole that was tapped
     */
    private void onMoleTapped(Mole mole) {
        if (!isGameRunning || !mole.isVisible()) {
            return;
        }
        currentScore++;
        updateScoreText();

        // The mole has been whacked: hide it now so it cannot be hit twice.
        mole.setVisible(false);
        if (mole.getIndex() == currentMoleIndex) {
            currentMoleIndex = -1;
        }
    }

    /**
     * Ends the game: stops the mole loop, clears the grid and opens the player screen
     * with the final score.
     */
    private void endGame() {
        isGameRunning = false;
        stopMoleLoop();
        hideMole();

        Intent intent = new Intent(context, PlayerActivity.class);
        intent.putExtra(PlayerActivity.EXTRA_SCORE, currentScore);
        context.startActivity(intent);
    }
}
