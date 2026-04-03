package com.example.forkstack.presentation.managers;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import java.util.ArrayList;
import java.util.List;

public abstract class ViewManager<T> {
    protected final Context context;
    protected final LinearLayout container;
    protected final LayoutInflater inflater;

    public ViewManager(Context context, LinearLayout container, ImageButton addButton) {
        this.context = context;
        this.container = container;
        this.inflater = LayoutInflater.from(context);

        addButton.setOnClickListener(v -> addEmptyRow());
    }

    public void addEmptyRow() {
        addRow(null);
    };

    /**
     * Adds a new row.
     * @param preset The item to populate the row with, or null for empty inputs.
     */
    public abstract void addRow(T preset);

    /**
     * Collect all inputs by the user into a list.
     * @return a list of inputs by the user.
     */
    public List<T> collectItems() {
        List<T> items = new ArrayList<>();

        for (int i = 0; i < container.getChildCount(); i++) {
            View row = container.getChildAt(i);
            T item = extractItemFromRow(row);

            if (item != null) {
                items.add(item);
            }
        }

        return items;
    };

    /**
     * Extracts information from a row.
     * @param row to extract information from.
     * @return an object with its values from the row.
     */
    protected abstract T extractItemFromRow(View row);

    /**
     * Clears all views in the container.
     */
    protected void clear() {
        container.removeAllViews();
    }
}
