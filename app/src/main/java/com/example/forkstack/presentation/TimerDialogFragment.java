package com.example.forkstack.presentation;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import com.example.forkstack.R;

import java.util.Locale;
import java.util.Objects;

public class TimerDialogFragment extends DialogFragment {

    private static final String ARG_SECONDS = "seconds";

    private ImageButton timerButton;
    private TextView timerDisplay;
    private ImageButton playButton;
    private ImageButton pauseButton;
    private ImageButton resetButton;

    private CountDownTimer countDownTimer;
    private long remainingMillis;
    private long initialMillis;
    private boolean isRunning = false;

    public static TimerDialogFragment newInstance(long seconds, ImageButton timerButton) {
        TimerDialogFragment fragment = new TimerDialogFragment();
        fragment.timerButton = timerButton;
        Bundle args = new Bundle();
        // Inject total seconds into the fragment.
        args.putLong(ARG_SECONDS, seconds);
        fragment.setArguments(args);
        return fragment;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        initialMillis = getArguments().getLong(ARG_SECONDS, 0) * 1000;
        remainingMillis = initialMillis;

        View view = LayoutInflater.from(getContext()).inflate(R.layout.modal_timer, null);
        initializeViews(view);

        updateDisplay();

        setupEventListeners();

        return new AlertDialog.Builder(requireContext())
                .setView(view)
                .setNegativeButton("Close", null)
                .create();
    }

    private void start() {
        if (timerButton != null) timerButton.setColorFilter(null);
        countDownTimer = new CountDownTimer(remainingMillis, 1000) {
            @Override
            public void onTick(long ms) {
                remainingMillis = ms;
                updateDisplay();
            }

            @Override
            public void onFinish() {
                remainingMillis = 0;
                isRunning = false;
                updateDisplay();
                playButton.setVisibility(View.VISIBLE);
                pauseButton.setVisibility(View.GONE);

                completeTimer();

                dismiss();
            }
        }.start();

        isRunning = true;
        playButton.setVisibility(View.GONE);
        pauseButton.setVisibility(View.VISIBLE);
    }

    private void pause() {
        countDownTimer.cancel();
        isRunning = false;
        playButton.setVisibility(View.VISIBLE);
        pauseButton.setVisibility(View.GONE);
    }

    private void reset() {
        if (countDownTimer != null) countDownTimer.cancel();
        isRunning = false;
        remainingMillis = initialMillis;
        updateDisplay();
        playButton.setVisibility(View.VISIBLE);
        pauseButton.setVisibility(View.GONE);
    }

    private void updateDisplay() {
        timerDisplay.setText(String.format(Locale.getDefault(), "%02d:%02d",
                remainingMillis / 1000 / 60, (remainingMillis / 1000) % 60));
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) countDownTimer.cancel();
    }

    private void initializeViews(View view) {
        timerDisplay = view.findViewById(R.id.timer_display);
        playButton = view.findViewById(R.id.play_button);
        pauseButton = view.findViewById(R.id.pause_button);
        resetButton = view.findViewById(R.id.reset_button);
    }

    private void setupEventListeners() {
        playButton.setOnClickListener(v -> start());
        pauseButton.setOnClickListener(v -> pause());
        resetButton.setOnClickListener(v -> reset());
    }

    private void completeTimer() {
        if (timerButton != null) timerButton.setColorFilter(
                requireContext().getColor(R.color.primary), PorterDuff.Mode.SRC_IN
        );
    }
}