package com.example.courtcounter;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    int score = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
    private void displayTeamA(int score) {
        TextView  scoreView = (TextView) findViewById(R.id.team_a_score);
        scoreView.setText(String.valueOf(score));
    }
    public void button1a(View view) {
    score = score + 3;
    displayTeamA(score);
    }
    public void button2a(View view) {
    score = score+2;
    displayTeamA(score);
    }
    public void button3a(View view) {
    score = score +1;
    displayTeamA(score);
    }

    private void displayTeamB(int score) {
        TextView  scoreView = (TextView) findViewById(R.id.team_b_score);
        scoreView.setText(String.valueOf(score));
    }
    public void button1b(View view) {
        score = score + 3;
        displayTeamB(score);
    }
    public void button2b(View view) {
        score = score+2;
        displayTeamB(score);
    }
    public void button3b(View view) {
        score = score +1;
        displayTeamB(score);
    }

    public void reset(View view) {
        score = 0;
        displayTeamA(score);
        displayTeamB(score);
    }
}