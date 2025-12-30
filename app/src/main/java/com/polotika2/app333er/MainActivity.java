package com.polotika2.app333er;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTotalMinutes;
    private TextView textResult;
    private AppCompatButton btnCopy, btnShare;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTotalMinutes = findViewById(R.id.editTotalMinutes);
        textResult = findViewById(R.id.textHourMinuteResult);
        btnCopy = findViewById(R.id.btnCopyHourMinute);
        btnShare = findViewById(R.id.btnShareHourMinute);

        findViewById(R.id.btnCalculateHourMinute)
                .setOnClickListener(v -> calculateTime());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        findViewById(R.id.btnResetHourMinute)
                .setOnClickListener(v -> reset());
    }

    private void calculateTime() {
        String minStr = editTotalMinutes.getText().toString().trim();

        if (minStr.isEmpty()) {
            Toast.makeText(this, "Enter total minutes", Toast.LENGTH_SHORT).show();
            return;
        }

        int totalMinutes = Integer.parseInt(minStr);
        if (totalMinutes < 0) {
            Toast.makeText(this, "Invalid minutes", Toast.LENGTH_SHORT).show();
            return;
        }

        int hours = totalMinutes / 60;
        int remainingMinutes = totalMinutes % 60;
        double decimalHours = totalMinutes / 60.0;

        DecimalFormat df = new DecimalFormat("#.##");

        resultText =
                "Hours: " + hours + "\n" +
                        "Remaining minutes: " + remainingMinutes + "\n" +
                        "Decimal hours: " + df.format(decimalHours);

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setPrimaryClip(
                ClipData.newPlainText("HourMinuteBreak", resultText));
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(intent, "Share Result"));
    }

    private void reset() {
        editTotalMinutes.setText("");
        textResult.setText("Time breakdown will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
        resultText = "";
    }
}
