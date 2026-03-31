package com.example.forkstack.presentation;

import android.content.Context;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import com.example.forkstack.business.services.TagManager;
import com.google.android.flexbox.FlexboxLayout;

public class ViewManagerFactory {
    public static IngredientsViewManager createIngredientsManager(Context context, LinearLayout container, ImageButton addBtn) {
        return new IngredientsViewManager(context, container, addBtn);
    }

    public static StepsViewManager createStepsManager(Context context, LinearLayout container, ImageButton addBtn) {
        return new StepsViewManager(context, container, addBtn);
    }

    public static TagsViewManager createTagsManager(Context context, FlexboxLayout container, ImageButton addBtn, TagManager tagManager) {
        return new TagsViewManager(context, container, addBtn, tagManager);
    }
}
