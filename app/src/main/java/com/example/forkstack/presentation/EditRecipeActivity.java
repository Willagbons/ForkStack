package com.example.forkstack.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.forkstack.R;
import com.example.forkstack.application.AppServices;
import com.example.forkstack.business.services.RecipeManagerImpl;
import com.example.forkstack.models.Ingredient;
import com.example.forkstack.models.InstructionStep;
import com.example.forkstack.models.Recipe;
import com.example.forkstack.models.TimedInstructionStep;
import com.example.forkstack.models.Unit;

import java.util.ArrayList;
import java.util.List;

public class EditRecipeActivity extends AppCompatActivity {

    private RecipeManagerImpl recipeManager;

    private EditText nameInput;
    private EditText servingsInput;
    private Button saveButton;

    private LinearLayout ingredientContainer;
    private LinearLayout stepContainer;
    private ImageButton btnAddIngredient;
    private ImageButton btnAddStep;

    private String userId;
    private String recipeId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_recipe);

        recipeManager = AppServices.getRecipeManager();

        nameInput = findViewById(R.id.input_recipe_name);
        servingsInput = findViewById(R.id.input_servings);
        saveButton = findViewById(R.id.btn_save_changes);

        ingredientContainer = findViewById(R.id.container_ingredients);
        stepContainer = findViewById(R.id.container_steps);
        btnAddIngredient = findViewById(R.id.btn_add_ingredient);
        btnAddStep = findViewById(R.id.btn_add_step);

        userId = getIntent().getStringExtra(DashboardActivity.EXTRA_USER_ID);
        if (userId == null || userId.trim().isBlank()) {
            Toast.makeText(this, "Missing user session. Please log in again.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        recipeId = getIntent().getStringExtra(DashboardActivity.EXTRA_RECIPE_ID);
        if (recipeId == null || recipeId.trim().isBlank()) {
            Toast.makeText(this, "Invalid recipe", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        btnAddIngredient.setOnClickListener(v -> addIngredientRow(null));
        btnAddStep.setOnClickListener(v -> addStepRow(null));

        loadRecipe();
        saveButton.setOnClickListener(v -> saveChanges());
    }

    private void loadRecipe() {
        try {
            Recipe recipe = recipeManager.getRecipeById(userId, recipeId);

            nameInput.setText(recipe.getName());
            servingsInput.setText(String.valueOf(recipe.getServings()));

            ingredientContainer.removeAllViews();
            stepContainer.removeAllViews();

            for (Ingredient ing : recipe.getIngredients()) {
                addIngredientRow(ing);
            }
            for (InstructionStep step : recipe.getSteps()) {
                addStepRow(step);
            }

            if (ingredientContainer.getChildCount() == 0) addIngredientRow(null);
            if (stepContainer.getChildCount() == 0) addStepRow(null);

        } catch (Exception e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void addIngredientRow(Ingredient preset) {
        View row = LayoutInflater.from(this).inflate(R.layout.row_ingredient, ingredientContainer, false);

        EditText name = row.findViewById(R.id.ing_name);
        EditText qty = row.findViewById(R.id.ing_qty);
        Spinner unit = row.findViewById(R.id.ing_unit);
        ImageButton del = row.findViewById(R.id.btn_delete_ing);

        ArrayAdapter<Unit> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                Unit.values()
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        unit.setAdapter(adapter);

        if (preset != null) {
            name.setText(preset.getName());
            qty.setText(String.valueOf(preset.getQuantity()));

            int pos = adapter.getPosition(preset.getUnit());
            unit.setSelection(pos);
        }

        del.setOnClickListener(v -> ingredientContainer.removeView(row));
        ingredientContainer.addView(row);
    }

    private void addStepRow(InstructionStep preset) {
        View row = LayoutInflater.from(this).inflate(R.layout.row_step, stepContainer, false);

        EditText desc = row.findViewById(R.id.step_desc);
        EditText secondsInput = row.findViewById(R.id.step_seconds);
        ImageButton del = row.findViewById(R.id.btn_delete_step);

        if (preset != null) {
            desc.setText(preset.getDescription());

            if (preset instanceof TimedInstructionStep) {
                int seconds = ((TimedInstructionStep) preset).getSeconds();
                secondsInput.setText(String.valueOf(seconds));
            }
        }

        del.setOnClickListener(v -> stepContainer.removeView(row));
        stepContainer.addView(row);
    }

    private List<Ingredient> readIngredientsFromUI() {
        List<Ingredient> result = new ArrayList<>();

        for (int i = 0; i < ingredientContainer.getChildCount(); i++) {
            View row = ingredientContainer.getChildAt(i);

            EditText name = row.findViewById(R.id.ing_name);
            EditText qty = row.findViewById(R.id.ing_qty);
            EditText unit = row.findViewById(R.id.ing_unit);

            String n = name.getText().toString().trim();
            String u = unit.getText().toString().trim();
            String qStr = qty.getText().toString().trim();

            if (n.isEmpty() && u.isEmpty() && qStr.isEmpty()) continue;

            if (n.isEmpty()) throw new IllegalArgumentException("Ingredient name required");
            if (u.isEmpty()) throw new IllegalArgumentException("Ingredient unit required");

            double q;
            try {
                q = Double.parseDouble(qStr);
            } catch (Exception e) {
                throw new IllegalArgumentException("Ingredient quantity must be a number");
            }

            if (q <= 0) throw new IllegalArgumentException("Ingredient quantity must be > 0");

            Unit unitEnum;
            try {
                unitEnum = Unit.valueOf(u.toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid unit. Example: GRAM, CUP, LITER");
            }

            result.add(new Ingredient(n, q, unitEnum));
        }

        return result;
    }

    private List<InstructionStep> readStepsFromUI() {
        List<InstructionStep> result = new ArrayList<>();

        for (int i = 0; i < stepContainer.getChildCount(); i++) {
            View row = stepContainer.getChildAt(i);

            EditText desc = row.findViewById(R.id.step_desc);
            EditText secondsInput = row.findViewById(R.id.step_seconds);

            String d = desc.getText().toString().trim();
            String sStr = secondsInput.getText().toString().trim();

            if (d.isEmpty() && sStr.isEmpty()) continue;

            if (d.isEmpty()) throw new IllegalArgumentException("Step description required");

            if (sStr.isEmpty()) {
                result.add(new InstructionStep(d));
            } else {
                int s;
                try {
                    s = Integer.parseInt(sStr);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Step seconds must be a number");
                }

                if (s < 0) throw new IllegalArgumentException("Step seconds must be >= 0");

                result.add(new TimedInstructionStep(d, s));
            }
        }

        return result;
    }

    private void saveChanges() {
        String name = nameInput.getText().toString();
        String description = ((EditText) findViewById(R.id.input_description)).getText().toString();
        String servingsStr = servingsInput.getText().toString();

        int servings;
        try {
            servings = Integer.parseInt(servingsStr.trim());
        } catch (Exception e) {
            servingsInput.setError("Enter a number");
            return;
        }

        try {
            List<Ingredient> ingredients = readIngredientsFromUI();
            List<InstructionStep> steps = readStepsFromUI();

            recipeManager.updateRecipe(userId, recipeId, name, description, servings, ingredients, steps);

            Toast.makeText(this, "Updated!", Toast.LENGTH_SHORT).show();
            finish();
        } catch (IllegalArgumentException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
