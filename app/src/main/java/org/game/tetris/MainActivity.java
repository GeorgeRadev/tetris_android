package org.game.tetris;

import android.content.SharedPreferences;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Start screen: the "Tetris" title, the rotation-direction selector and a
 * Start button.
 */
public class MainActivity extends AppCompatActivity {

    public static final String PREFS = "tetris_prefs";
    public static final String KEY_ROTATE_LEFT_ON_UP = "rotate_left_on_up";
    public static final String KEY_HIGH_SCORE = "high_score";
    public static final String KEY_LAST_SCORE = "last_score";
    public static final String KEY_SOUND_ON = "sound_on";

    private TextView bestScoreValue;
    private TextView lastScoreValue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        bestScoreValue = (TextView) findViewById(R.id.bestScoreValue);
        lastScoreValue = (TextView) findViewById(R.id.lastScoreValue);

        ImageButton selectLeft = (ImageButton) findViewById(R.id.rotateLeftSelect);
        ImageButton selectRight = (ImageButton) findViewById(R.id.rotateRightSelect);
        boolean rotateLeft = prefs
                .getBoolean(KEY_ROTATE_LEFT_ON_UP, true);
        updateSelection(selectLeft, selectRight, rotateLeft);

        ImageButton selectSilent = (ImageButton) findViewById(R.id.silentSelect);
        ImageButton selectSound = (ImageButton) findViewById(R.id.soundSelect);
        boolean soundOn = prefs.getBoolean(KEY_SOUND_ON, true);
        updateSelection(selectSound, selectSilent, soundOn);
        selectLeft.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                selectDirection(true);
            }
        });
        selectRight.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                selectDirection(false);
            }
        });
        selectSound.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                selectSoundMode(true);
            }
        });
        selectSilent.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                selectSoundMode(false);
            }
        });

        TextView start = (TextView) findViewById(R.id.startButton);
        start.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, GameActivity.class));
            }
        });
    }

    /** Re-reads the scores each time the screen is shown, so they update after a game. */
    @Override
    protected void onResume() {
        super.onResume();
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        bestScoreValue.setText(String.valueOf(prefs.getInt(KEY_HIGH_SCORE, 0)));
        lastScoreValue.setText(String.valueOf(prefs.getInt(KEY_LAST_SCORE, 0)));
    }

    /** Radio behavior: exactly one button selected at all times. */
    private void selectDirection(boolean rotateLeft) {
        ImageButton selectLeft = (ImageButton) findViewById(R.id.rotateLeftSelect);
        ImageButton selectRight = (ImageButton) findViewById(R.id.rotateRightSelect);
        updateSelection(selectLeft, selectRight, rotateLeft);
        getSharedPreferences(PREFS, MODE_PRIVATE).edit()
                .putBoolean(KEY_ROTATE_LEFT_ON_UP, rotateLeft).apply();
    }

    private void updateSelection(ImageButton selectLeft, ImageButton selectRight, boolean rotateLeft) {
        int selected = R.drawable.bg_rotate_selected;
        int unselected = R.drawable.bg_rotate_unselected;
        selectLeft.setBackgroundResource(rotateLeft ? selected : unselected);
        selectRight.setBackgroundResource(!rotateLeft ? selected : unselected);
    }

    /** Radio behavior: exactly one button selected at all times. */
    private void selectSoundMode(boolean soundOn) {
        ImageButton selectSilent = (ImageButton) findViewById(R.id.silentSelect);
        ImageButton selectSound = (ImageButton) findViewById(R.id.soundSelect);
        updateSelection(selectSound, selectSilent, soundOn);
        getSharedPreferences(PREFS, MODE_PRIVATE).edit()
                .putBoolean(KEY_SOUND_ON, soundOn).apply();
    }
}
