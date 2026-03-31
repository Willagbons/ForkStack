package com.example.forkstack.presentation;

import android.app.AlertDialog;
import android.content.Context;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import com.example.forkstack.business.services.TagManager;
import com.example.forkstack.models.Tag;
import com.example.forkstack.presentation.constants.UIMessages;
import com.google.android.flexbox.FlexboxLayout;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TagsViewManager {
    private final Context context;
    private final FlexboxLayout tagContainer;
    private final ImageButton addTagButton;
    private final TagManager tagManager;

    private final Set<String> selectedTagNames = new HashSet<>();

    public TagsViewManager(Context context,
                           FlexboxLayout tagContainer,
                           ImageButton addTagButton,
                           TagManager tagManager) {
        this.context = context;
        this.tagContainer = tagContainer;
        this.addTagButton = addTagButton;
        this.tagManager = tagManager;

        this.addTagButton.setOnClickListener(v -> showTagPicker());
    }

    public void setTags(Set<String> tagNames) {
        selectedTagNames.clear();
        if (tagNames != null) {
            selectedTagNames.addAll(tagNames);
        }
        renderTags();
    }

    public Set<String> getSelectedTagNames() {
        return new HashSet<>(selectedTagNames);
    }

    private void showTagPicker() {
        List<Tag> tags = tagManager.getAllTags();
        String[] tagNames = new String[tags.size()];

        for (int i = 0; i < tags.size(); i++) {
            tagNames[i] = tags.get(i).getName();
        }

        new AlertDialog.Builder(context)
                .setTitle(UIMessages.DIALOG_SELECT_TAG)
                .setItems(tagNames, (dialog, which) -> {
                    selectedTagNames.add(tagNames[which]);
                    renderTags();
                })
                .show();
    }

    private void renderTags() {
        tagContainer.removeAllViews();

        for (String tagName : selectedTagNames) {
            Button chip = new Button(context);
            String chipText = tagName + " ✕";
            chip.setText(chipText);
            chip.setOnClickListener(v -> {
                selectedTagNames.remove(tagName);
                renderTags();
            });
            tagContainer.addView(chip);
        }
    }
}