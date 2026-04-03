package com.example.forkstack.presentation.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.forkstack.R;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.TimedInstructionStep;

import java.util.List;

public class StepAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final int TYPE_NORMAL = 0;
    private static final int TYPE_TIMED = 1;

    private final List<InstructionStep> steps;
    private final OnOpenTimerListener listener;

    public StepAdapter(List<InstructionStep> steps, OnOpenTimerListener listener) {
        this.steps = steps;
        this.listener = listener;
    }

    public interface OnOpenTimerListener {
        void onOpenTimer(TimedInstructionStep step, ImageButton timerButton);
    }

    /**
     * Gets the type of step.
     * One of two: TYPE_TIMED or TYPE_NORMAL.
     *
     * @param position to query.
     * @return the type of step.
     */
    @Override
    public int getItemViewType(int position) {
        InstructionStep step = steps.get(position);
        if (step instanceof TimedInstructionStep) {
            return TYPE_TIMED;
        }

        return TYPE_NORMAL;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());

        if (viewType == TYPE_TIMED) {
            View view = inflater.inflate(R.layout.item_timed_step, parent, false);
            return new TimedStepViewHolder(view);
        } else {
            View view = inflater.inflate(R.layout.item_step, parent, false);
            return new NormalStepViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        InstructionStep step = steps.get(position);

        if (holder instanceof TimedStepViewHolder) {
            ((TimedStepViewHolder) holder).bind((TimedInstructionStep) step, listener, position);
        } else {
            ((NormalStepViewHolder) holder).bind(step, position);
        }
    }

    @Override
    public int getItemCount() {
        return steps.size();
    }
}
