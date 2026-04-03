package com.example.forkstack.presentation.helpers;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.example.forkstack.R;
import com.google.android.flexbox.FlexboxLayout;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TagChipHelper {

    private TagChipHelper() { }

    public static void renderTags(FlexboxLayout container, Iterable<String> tagNames) {
        container.removeAllViews();
        Context context = container.getContext();

        List<String> sorted = getSortedTags(tagNames);

        if (sorted.isEmpty()) return;

        for (String tagName : sorted) {
            TextView tv = createTagChip(context, tagName);
            container.addView(tv);
        }
    }

    private static List<String> getSortedTags(Iterable<String> tagNames) {
        List<String> sorted = new ArrayList<>();
        for (String tag : tagNames) sorted.add(tag);
        Collections.sort(sorted);
        return sorted;
    }

    private static TextView createTagChip(Context context, String tagName) {
        TextView chip = new TextView(context);

        chip.setText(tagName);
        applyTextStyling(context, chip);
        applyChipBackground(context, chip, tagName);
        applyLayoutConstraints(chip);

        return chip;
    }

    private static void applyTextStyling(Context context, TextView chip) {
        chip.setTextSize(12);
        chip.setTextColor(ContextCompat.getColor(context, TagColorMapper.getTextColorRes()));
    }

    private static void applyChipBackground(Context context, TextView chip, String tagName) {
        GradientDrawable drawable = (GradientDrawable)
                ContextCompat.getDrawable(context, R.drawable.tag_chip_background);
        if (drawable != null) {
            drawable = (GradientDrawable) drawable.mutate();
            int backgroundColor = ContextCompat.getColor(context, TagColorMapper.getBackgroundColorRes(tagName));
            drawable.setColor(backgroundColor);

            chip.setBackground(drawable);
        }
    }

    private static void applyLayoutConstraints(TextView chip) {
        chip.setPadding(24, 12, 24, 12);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );

        params.setMargins(0, 0, 12, 12);
        chip.setLayoutParams(params);
    }
}