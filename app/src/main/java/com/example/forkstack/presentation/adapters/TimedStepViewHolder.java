package com.example.forkstack.presentation.adapters;

import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.forkstack.R;
import com.example.forkstack.business.services.RecipeFormatter;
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

        seconds.setText(RecipeFormatter.formatTime(step.getSeconds()));

        timer.setOnClickListener(v -> listener.onOpenTimer(step, timer));
    }



}
