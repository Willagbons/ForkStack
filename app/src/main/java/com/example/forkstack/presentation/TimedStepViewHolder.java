package com.example.forkstack.presentation;

import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.forkstack.R;
import com.example.forkstack.models.TimedInstructionStep;

public class TimedStepViewHolder extends RecyclerView.ViewHolder {
    private final TextView description;
    private final TextView seconds;
    private final ImageButton timer;

    public TimedStepViewHolder(View itemView) {
        super(itemView);
        this.description = itemView.findViewById(R.id.item_timed_step_description);
        this.seconds = itemView.findViewById(R.id.item_timed_step_seconds);
        this.timer = itemView.findViewById(R.id.item_timed_step_timer);
    }

    /**
     * Binds the instruction step's details into the view.
     *
     * @param step to be displayed.
     */
    public void bind(TimedInstructionStep step, StepAdapter.OnOpenTimerListener listener, int position) {
        String descriptionText = position + 1 + ". " + step.getDescription();
        description.setText(descriptionText);

        String time = formatTime(step);
        seconds.setText(time);

        timer.setOnClickListener(v -> listener.onOpenTimer(step, timer));
    }

    /**
     * Formats the time from the step into Mm Ss, where
     * M: number of minutes left.
     * S: number of remaining seconds.
     *
     * @param step to format the time for.
     * @return an Mm Ss formatted string.
     */
    private String formatTime(TimedInstructionStep step) {
        int sec = step.getSeconds();
        int min = sec / 60;
        int remainingSec = sec % 60;

        if (min == 0) return remainingSec + "s";
        return min + "m " + remainingSec + "s";
    }
}
