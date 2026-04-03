package com.example.forkstack.presentation.adapters;

import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.forkstack.R;
import com.example.forkstack.models.InstructionStep;

public class NormalStepViewHolder extends RecyclerView.ViewHolder {
    private final TextView description;

    public NormalStepViewHolder(View itemView) {
        super(itemView);
        this.description = itemView.findViewById(R.id.item_step_description);
    }

    public void bind(InstructionStep step, int position) {
        String descriptionText = position + 1 + ". " + step.getDescription();
        description.setText(descriptionText);
    }
}
