package com.example.forkstack.presentation.helpers;

import android.content.Context;
import android.util.AttributeSet;

import androidx.recyclerview.widget.RecyclerView;

public class WrappingRecyclerView extends RecyclerView {
    public WrappingRecyclerView(Context context) { super(context); }
    public WrappingRecyclerView(Context context, AttributeSet attrs) { super(context, attrs); }
    public WrappingRecyclerView(Context context, AttributeSet attrs, int defStyle) { super(context, attrs, defStyle); }

    @Override
    protected void onMeasure(int widthSpec, int heightSpec) {
        super.onMeasure(widthSpec, MeasureSpec.makeMeasureSpec(Integer.MAX_VALUE >> 2, MeasureSpec.AT_MOST));
    }
}
