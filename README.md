# Whack-a-Mole — COMPX202/Y05853 Assignment Two

Gao Yin (20243006965)

An Android implementation of the classic Whack-a-Mole arcade game, built for
COMPX202/Y05853 Assignment Two. A mole appears in a random hole of a 3 x 3 grid every
second for 30 seconds; each whack scores a point and the five best scores are kept in a
leaderboard. The app is written in Java with the Material 3 theme and `minSdk 24`.

## Screens and navigation

The four screens follow the Activities and the UML State Diagram in Appendices A–C:

- **MainActivity** — banner, *Play Game* and *Leaderboard* buttons.
- **GameActivity** — logo, *Time* / *Score* labels and the 3 x 3 grid of holes.
- **PlayerActivity** — the score of the finished game, a name field, six avatar
  colours and *Submit*.
- **LeaderboardActivity** — the five best scores.

| From | Action | To |
| --- | --- | --- |
| MainActivity | Play Game | GameActivity |
| MainActivity | Leaderboard | LeaderboardActivity |
| GameActivity | 30 second countdown finishes | PlayerActivity |
| GameActivity | Back | MainActivity |
| PlayerActivity | Submit (name and avatar valid) | LeaderboardActivity |
| PlayerActivity | Back | MainActivity |
| LeaderboardActivity | Back | MainActivity |
| MainActivity | Back | exit |

Back always returns to MainActivity because `GameActivity` and `PlayerActivity` are
declared with `android:noHistory="true"`, which removes them from the back stack as
soon as the player leaves them (Appendix E, snippet 3).

## How the assignment parts map to the code

| Part | Where it lives |
| --- | --- |
| A — Activities | `MainActivity`, `GameActivity`, `PlayerActivity`, `LeaderboardActivity`, declared in `AndroidManifest.xml` |
| A — Git | `20243006965-AssignmentTwo` repository; one commit per part (see `git log`) |
| B — User interfaces | `res/layout/activity_main.xml`, `activity_game.xml`, `activity_player.xml`, `activity_leaderboard.xml`, built node by node from Appendix A |
| C — Functionality | `MainActivity.onClickPlay()` / `onClickLeaderboard()`, `PlayerActivity.onclickSubmit()`, `LeaderboardActivity.onCreate()` |
| D — Game play | `GameLogic` (mole loop with `Handler`, 30 s `CountDownTimer`, scoring), `Mole`, `Player`, `Leaderboard` |
| B/D — images | `res/drawable/img_*.png` (supplied with the assignment) |
| I — Code quality | Javadoc on every class and method, one responsibility per class, no hard-coded strings, unit tests in `app/src/test` |

## Game play

`GameLogic` owns the nine `Mole` objects of the grid and the two clocks of the game:

- **Mole loop** — a `Runnable` posted to a `Handler` on the main thread. The first mole
  appears as soon as the game starts; every `MOLE_DISPLAY_TIME` (1000 ms) the old mole
  is hidden and a new one is shown in a random hole. Nothing blocks the UI thread
  (Appendix E, snippet 1).
- **Timer** — a `CountDownTimer` of `GAME_DURATION` (30000 ms) ticking every second. Each
  tick updates the *Time* label; `onFinish()` stops the mole loop and opens
  `PlayerActivity` with the score in the `extra_score` Intent extra (Appendix E,
  snippet 2).
- **Scoring** — tapping a hole that shows a mole adds one point, updates the *Score*
  label and hides that mole immediately, so one mole can only be whacked once. Tapping
  an empty hole does nothing.
- **Lifecycle** — `GameActivity.onDestroy()` calls `GameLogic.stopGame()`, which cancels
  the countdown and removes the mole callbacks, so no work happens after the screen has
  closed.

`PlayerActivity.onclickSubmit()` rejects an empty name or a missing avatar colour with
a `Toast`. Otherwise it builds a `Player` with the chosen avatar drawable and the final
score and passes it to the singleton `Leaderboard.updateLeaderboard()`, which inserts
the score, sorts from highest to lowest and keeps only the best five.
`LeaderboardActivity` then fills the five rows (avatar, *name* scored:, score) and hides
the rows that have no player yet.

## Where the code goes slightly beyond the diagrams

The diagrams leave a few things open; these are the decisions that were made:

1. **`onClick` methods take a `View` parameter** (`onClickPlay(View)`,
   `onClickLeaderboard(View)`, `onclickSubmit(View)`). `android:onClick` in XML requires
   it; the class diagram shows the methods without parameters.
2. **Radio buttons have ids** (`rb_grey`, `rb_blue`, `rb_orange`, `rb_green`,
   `rb_purple`, `rb_pink`) so `onclickSubmit()` can map the selected colour to the
   matching avatar drawable. The layout diagram gives `RadioButton` nodes no ids.
3. **Leaderboard rows have ids** (`ll_leaderboard_row1` to `ll_leaderboard_row5`) so
   rows without a player can be hidden.
4. **`GameLogic` additions**: `stopGame()` (public, called from `GameActivity.onDestroy()`),
   plus the private helpers `onMoleTapped(Mole)` and `endGame()`. The requirement
   methods `startGame()`, `startTimer()`, `startMoleLoop()`, `stopMoleLoop()`,
   `showMole()`, `hideMole()` and `updateScoreText()` keep the names and signatures from
   the diagram.
5. **`MOLE_DISPLAY_TIME`, `GAME_DURATION` and `MAX_LEADERBOARD_SIZE`** are
   `private static final` constants, and `leaderboardInstance` is `private static`
   because it is the stored instance of the singleton. Java has no instance-level
   constants, so they are static.
6. **Time label wording.** The running app shows `Time: 14` as in the Appendix B
   screenshot (`Time: %1$d`), while the layout diagram shows the initial placeholder
   `text = "Timer: 0"`; the layout keeps the screenshot wording `Time: 0` as its
   placeholder so the label does not jump when the first tick arrives.
7. **`textAppearance` names.** `Large` and `Medium` map to
   `?android:attr/textAppearanceLarge` / `?android:attr/textAppearanceMedium`; `Title`
   and `Headline` map to the Material 3 `?attr/textAppearanceTitleMedium` and
   `?attr/textAppearanceHeadlineSmall`.
8. **Theme.** `Theme.Material3.Light.NoActionBar` with `colorPrimary` = `#6750A4`
   gives the purple buttons and radio buttons of the screenshots; the layout root
   backgrounds stay white as the diagrams require.

## Building and running

Open the folder in Android Studio and run the `app` configuration, or from a terminal:

```
./gradlew assembleDebug        # build app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest    # unit tests for the Leaderboard class
```

`LeaderboardTest` covers sorting, trimming to five scores, tie handling and the
singleton; the other classes are exercised through the app itself.

## Repository layout

```
app/src/main/java/com/example/a20243006965_assignmenttwo/
    MainActivity.java        GameActivity.java
    PlayerActivity.java      LeaderboardActivity.java
    Mole.java                GameLogic.java
    Player.java              Leaderboard.java
app/src/main/res/layout/      one layout per Activity (Appendix A)
app/src/main/res/drawable/    images supplied with the assignment + launcher vector
app/src/main/res/values/      colors.xml, strings.xml, themes.xml
app/src/test/                 LeaderboardTest, ExampleUnitTest
```
