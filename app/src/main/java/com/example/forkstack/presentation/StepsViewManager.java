package com.example.forkstack.presentation;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import com.example.forkstack.R;
import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.TimedInstructionStep;

public class StepsViewManager extends ViewManager<InstructionStep> {
    public StepsViewManager(Context context, LinearLayout container, ImageButton addButton) {
        super(context, container, addButton);
    }

    @Override
    public void addRow(InstructionStep preset) {
        // Get UI elements.
        // Get row of inputs.
        View row = inflater.inflate(R.layout.row_step, container, false);

        // Get each input from the row.
        EditText descriptionInput = row.findViewById(R.id.step_desc);
        EditText secondsInput = row.findViewById(R.id.step_seconds);
        // Get delete button, which deletes the input row.
        ImageButton deleteButton = row.findViewById(R.id.btn_delete_step);

        // Populates the row with preset values.
        if (preset != null) {
            populateRow(descriptionInput, secondsInput, preset);
        }

        // Setup listener for the delete button.
        deleteButton.setOnClickListener(v -> container.removeView(row));
        // Add the row to its parent container.
        container.addView(row);
    }

    @Override
    protected InstructionStep extractItemFromRow(View row) {
        // Get UI elements.
        EditText descriptionInput = row.findViewById(R.id.step_desc);
        EditText secondsInput = row.findViewById(R.id.step_seconds);

        // Get user inputs.
        String description = descriptionInput.getText().toString().trim();
        String secondsStr = secondsInput.getText().toString().trim();

        // Validate inputs.
        if (description.isEmpty()) throw new IllegalArgumentException(ValidationMessages.STEP_DESCRIPTION_REQUIRED);
        // If seconds were not input, create and return an InstructionStep object.
        if (secondsStr.isEmpty()) return new InstructionStep(description);

        // Parse the secondsStr into int.
        int seconds = validateAndParseSeconds(secondsStr);

        // If seconds input was 0, return a new InstructionStep object.
        if (seconds == 0) {
            return new InstructionStep(description);
        }

        // If seconds input was greater than 0, return a new TimedInstructionStep object.
        return new TimedInstructionStep(description, seconds);
    }

    /**
     * Populates rows with inputs using a preset set of values for step.
     * @param descriptionInput for the description of the step.
     * @param secondsInput for the seconds duration of the step.
     * @param preset for the ingredient.
     */
    private void populateRow(EditText descriptionInput, EditText secondsInput, InstructionStep preset) {
        descriptionInput.setText(preset.getDescription());

        // Populate seconds field only if it is a TimedInstructionStep.
        if (preset instanceof TimedInstructionStep) {
            TimedInstructionStep timedStep = (TimedInstructionStep) preset;
            secondsInput.setText(String.valueOf(timedStep.getSeconds()));
            ImageButton timer = new ImageButton(context);
            timer.setImageResource(R.drawable.ic_stopwatch_16);
        }
    }

    /**
     * Validates and parses the quantity string into an int.
     * Uses single method to avoid parsing twice and will always need validation prior to parsing.
     * @param secondsStr - User input string value of seconds.
     * @return the quantity as an int.
     */
    private int validateAndParseSeconds(String secondsStr) {
        try {
            int seconds = Integer.parseInt(secondsStr);

            if (seconds < 0) {
                throw new IllegalArgumentException(ValidationMessages.STEP_TIME_INVALID);
            }

            return seconds;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ValidationMessages.STEP_SECONDS_NOT_NUMBER);
        }
    }
}
