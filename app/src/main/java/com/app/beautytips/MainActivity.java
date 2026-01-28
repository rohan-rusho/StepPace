package com.app.beautytips;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextSteps, editTextTime;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textStepPaceResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextSteps = findViewById(R.id.editTextSteps);
        editTextTime = findViewById(R.id.editTextTime);
        btnCalculate = findViewById(R.id.btnCalculateStepPace);
        btnCopy = findViewById(R.id.btnCopyStepPace);
        btnShare = findViewById(R.id.btnShareStepPace);
        btnReset = findViewById(R.id.btnResetStepPace);
        resultCard = findViewById(R.id.resultCardStepPace);
        textStepPaceResult = findViewById(R.id.textStepPaceResult);

        resultCard.setVisibility(View.VISIBLE);
        textStepPaceResult.setText("Steps per minute will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateStepPace();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateStepPace() {
        String stepsStr = editTextSteps.getText().toString().trim();
        String timeStr = editTextTime.getText().toString().trim();

        if (stepsStr.isEmpty() || timeStr.isEmpty()) {
            Toast.makeText(this, "Enter both steps and time.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int steps = Integer.parseInt(stepsStr);
            double time = Double.parseDouble(timeStr);

            if (steps < 0 || time <= 0) {
                resultText = "Steps must be non-negative, time must be positive.";
            } else {
                double pace = steps / time;
                resultText = "Steps per minute: " + String.format("%.2f", pace) +
                        "\nSteps: " + steps +
                        "\nTime: " + String.format("%.2f", time) + " min";
            }
            textStepPaceResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("StepPace Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextSteps.setText("");
        editTextTime.setText("");
        resultText = "";
        textStepPaceResult.setText("Steps per minute will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}