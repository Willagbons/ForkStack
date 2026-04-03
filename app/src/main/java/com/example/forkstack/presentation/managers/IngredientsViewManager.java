package com.example.forkstack.presentation.managers;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Spinner;

import com.example.forkstack.R;
import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.Unit;

public class IngredientsViewManager extends ViewManager<Ingredient> {
    public IngredientsViewManager(Context context, LinearLayout container, ImageButton addButton) {
        super(context, container, addButton);
    }

    @Override
    public void addRow(Ingredient preset) {
        // Get UI elements.
        // Get row of inputs.
        View row = inflater.inflate(R.layout.row_ingredient, container, false);

        // Get each input from the row.
        EditText nameInput = row.findViewById(R.id.ing_name);
        EditText qtyInput = row.findViewById(R.id.ing_qty);
        Spinner unitSpinner = row.findViewById(R.id.ing_unit);
        // Get delete button, which deletes the input row.
        ImageButton deleteButton = row.findViewById(R.id.btn_delete_ing);

        // Sets up the dropdown for unit.
        setupUnitSpinner(unitSpinner);
        qtyInput.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(7) });

        // Populates the row with preset values.
        if (preset != null) {
            populateRow(nameInput, qtyInput, unitSpinner, preset);
        }

        // Setup listener for the delete button.
        deleteButton.setOnClickListener(v -> container.removeView(row));
        // Add the row to its parent container.
        container.addView(row);
    }

    @Override
    protected Ingredient extractItemFromRow(View row) {
        // Get UI elements.
        EditText nameInput = row.findViewById(R.id.ing_name);
        EditText qtyInput = row.findViewById(R.id.ing_qty);
        Spinner unitSpinner = row.findViewById(R.id.ing_unit);

        // Extract string value from name and validate it.
        String name = nameInput.getText().toString().trim();
        if (name.isEmpty()) throw new IllegalArgumentException(ValidationMessages.INGREDIENT_NAME_REQUIRED);

        // Get double value for quantity.
        String qtyStr = qtyInput.getText().toString().trim();
        double qty = validateAndParseQuantity(qtyStr);

        // Get unit from spinner.
        Unit unit = (Unit) unitSpinner.getSelectedItem();

        // Create the new Ingredient object.
        return new Ingredient(name, qty, unit);
    }

    /**
     * Sets up the dropdown that allows the user to select a unit for their ingredient.
     * Unit includes a set of default values which can be seen in the models/Unit.java file.
     * @param spinner for unit values.
     */
    private void setupUnitSpinner(Spinner spinner) {
        // Create a simple adapter for the dropdown view.
        ArrayAdapter<Unit> adapter = new ArrayAdapter<>(
                context,
                android.R.layout.simple_spinner_item,
                Unit.values()
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    /**
     * Populates rows with inputs using a preset set of values for ingredient.
     * @param nameInput for the name of the ingredient.
     * @param qtyInput for the quantity of the ingredient.
     * @param unitSpinner for the unit of the ingredient.
     * @param preset for the ingredient.
     */
    private void populateRow(EditText nameInput, EditText qtyInput, Spinner unitSpinner, Ingredient preset) {
        // Get string inputs.
        nameInput.setText(preset.getName());
        qtyInput.setText(String.valueOf(preset.getQuantity()));

        // Find the unit value by iterating through all Unit values.
        int position = 0;
        for (int i = 0; i < Unit.values().length; i++) {
            if (Unit.values()[i] == preset.getUnit()) {
                position = i;
                break;
            }
        }

        // Set spinner to the required unit.
        unitSpinner.setSelection(position);
    }

    /**
     * Validates and parses the quantity string into a double.
     * Uses single method to avoid parsing twice and will always need validation prior to parsing.
     * @param qtyStr - User input string value of quantity.
     * @return the quantity as a double.
     */
    private double validateAndParseQuantity(String qtyStr) {
        if (qtyStr.isEmpty()) throw new IllegalArgumentException(ValidationMessages.INGREDIENT_QUANTITY_REQUIRED);

        try {
            double quantity = Double.parseDouble(qtyStr);

            if (quantity <= 0) {
                throw new IllegalArgumentException(ValidationMessages.INGREDIENT_QUANTITY_INVALID);
            }

            return quantity;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ValidationMessages.INGREDIENT_QUANTITY_NOT_NUMBER);
        }
    }
}
