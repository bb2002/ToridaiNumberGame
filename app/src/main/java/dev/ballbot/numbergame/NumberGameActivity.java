package dev.ballbot.numbergame;

import android.os.Bundle;
import android.os.PersistableBundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.ComponentActivity;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import java.util.Random;

public class NumberGameActivity extends ComponentActivity
        implements TextWatcher, View.OnClickListener {
    private ConstraintLayout gameView = null;
    private ConstraintLayout winView = null;
    private ConstraintLayout dieView = null;
    private LinearLayout hintUpView = null;
    private LinearLayout hintDownView = null;
    private TextView hintNoView = null;
    private EditText answerEdit = null;
    private Button answerButton = null;
    private Button resetButtonSuccess = null;
    private Button resetButtonFailed = null;
    private ImageView[] heartImages;
    private int answer = 0;
    private int heart = 5;
    private String userAnswer = null;




        @Override
        protected void onCreate(@Nullable Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.number_game_activity);
        System.out.println("asdfasfasdfasfdsa");

        this.gameView = findViewById(R.id.game_view);
        this.winView = findViewById(R.id.win_view);
        this.dieView = findViewById(R.id.die_view);
        this.hintUpView = findViewById(R.id.hint_up);
        this.hintDownView = findViewById(R.id.hint_down);
        this.answerEdit = findViewById(R.id.edtNumber);
        this.answerButton = findViewById(R.id.btnCheck);
        this.hintNoView = findViewById(R.id.txtSubtitle);
        this.resetButtonSuccess = findViewById(R.id.btnRestartSuccess);
        this.resetButtonFailed = findViewById(R.id.btnRestartFailed);
        this.heartImages = new ImageView[]{
                findViewById(R.id.heart1),
                findViewById(R.id.heart2),
                findViewById(R.id.heart3),
                findViewById(R.id.heart4),
                findViewById(R.id.heart5),
        };

        this.answerButton.setOnClickListener(this);
        this.resetButtonFailed.setOnClickListener(this);
        this.resetButtonSuccess.setOnClickListener(this);
        this.answerEdit.addTextChangedListener(this);

        this.resetGame();
    }

    private void resetGame() {
        this.gameView.setVisibility(View.VISIBLE);
        this.winView.setVisibility(View.INVISIBLE);
        this.dieView.setVisibility(View.INVISIBLE);
        this.hintUpView.setVisibility(View.INVISIBLE);
        this.hintDownView.setVisibility(View.INVISIBLE);
        this.hintNoView.setVisibility(View.VISIBLE);

        Random random = new Random();
        this.answer = random.nextInt(15) + 1;
        this.heart = 5;

        this.renderHeart();
    }

    private void checkAnswer() {
        int ans = Integer.parseInt(this.userAnswer);

        if (answer == ans) {
            this.youWin();
            return;
        }

        if (this.heart <= 0) {
            this.youLose();
        } else {
            this.delHeart();
        }

        if (answer > ans) {
            this.biggerThen();
        } else {
            this.lessThen();
        }

    }

    private void biggerThen() {
        this.hintUpView.setVisibility(View.VISIBLE);
        this.hintDownView.setVisibility(View.INVISIBLE);
        this.hintNoView.setVisibility(View.INVISIBLE);
    }

    private void lessThen() {
        this.hintUpView.setVisibility(View.INVISIBLE);
        this.hintDownView.setVisibility(View.VISIBLE);
        this.hintNoView.setVisibility(View.INVISIBLE);
    }

    private void youWin() {
        this.gameView.setVisibility(View.INVISIBLE);
        this.winView.setVisibility(View.VISIBLE);
        this.dieView.setVisibility(View.INVISIBLE);
    }

    private void delHeart() {
        this.heart--;
        this.renderHeart();
    }

    private void youLose() {
        this.gameView.setVisibility(View.INVISIBLE);
        this.winView.setVisibility(View.INVISIBLE);
        this.dieView.setVisibility(View.VISIBLE);
    }

    private void renderHeart() {
        for (int i = 4; i >= 0 ; i--) {
            if (this.heart > i) {
                this.heartImages[i].setImageDrawable(getDrawable(R.drawable.heart));
            } else {
                this.heartImages[i].setImageDrawable(getDrawable(R.drawable.broken_heart));
            }
        }
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {

    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        this.userAnswer = s.toString();
    }

    @Override
    public void afterTextChanged(Editable s) {

    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnCheck) {
            this.checkAnswer();
        } else {
            this.resetGame();
        }
    }
}
