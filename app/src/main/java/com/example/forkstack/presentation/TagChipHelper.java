package com.example.forkstack.presentation;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.example.forkstack.R;
import com.example.forkstack.presentation.constants.UIMessages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Renders a sorted list of tags
 */

public class TagChipHelper {

    private TagChipHelper() { }

    public static void renderTags(LinearLayout container, Iterable<String> tagNames) {
        // Clean existing container.
        container.removeAllViews();
        Context context = container.getContext();

        // Sort tags alphabetixally.
        List<String> sorted = new ArrayList<>();
        for (String tag : tagNames) sorted.add(tag);
        Collections.sort(sorted);

        // If tag list is empty, display placeholder text.
        if (sorted.isEmpty()) {
            TextView empty = new TextView(context);
            empty.setText(UIMessages.TAGS_NONE);
            empty.setTextSize(14);
            container.addView(empty);
            return;
        }

        // Dynamically create tags.
        for (String tagName : sorted) {
            TextView tv = new TextView(context);
            tv.setText(tagName);
            tv.setTextSize(12);
            tv.setPadding(24, 12, 24, 12);

            // Different colors for different tags.
            GradientDrawable chipBackground = (GradientDrawable)
                    ContextCompat.getDrawable(context, R.drawable.tag_chip_background).mutate();
            chipBackground.setColor(ContextCompat.getColor(
                    context,
                    TagColorMapper.getBackgroundColorRes(tagName)
            ));

            tv.setBackground(chipBackground);
            tv.setTextColor(ContextCompat.getColor(context, TagColorMapper.getTextColorRes()));

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 12);
            tv.setLayoutParams(params);

            container.addView(tv);
        }
    }
}