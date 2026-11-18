package com.petersoboyejo.tasktracker.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.petersoboyejo.tasktracker.R;

public class NavigationButton extends LinearLayout {

    private TextView titleTV, subtitleTV;
    private ImageView iconIV;

    public NavigationButton(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context, attrs);
    }

    private void init(Context context, @Nullable AttributeSet attrs) {
        setBackgroundResource(R.drawable.bg_action_card);
        setPadding(12, 12, 12, 12);
        LayoutInflater.from(context).inflate(R.layout.navigation_button, this, true);

        titleTV = findViewById(R.id.navigationButtonTitle);
        subtitleTV = findViewById(R.id.navigationButtonSubtitle);
        iconIV = findViewById(R.id.navigationButtonIcon);

        // Handle XML attributes
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.NavigationButton);
            try {
                // Title Attribute
                String titleAttr = a.getString(R.styleable.NavigationButton_title);
                if (titleAttr != null) {
                    titleTV.setText(titleAttr);
                }
                // Title Attribute
                String subtitleAttr = a.getString(R.styleable.NavigationButton_subtitle);
                if (subtitleAttr != null) {
                    subtitleTV.setText(subtitleAttr);
                }
                // Icon Attribute
                int iconResId = a.getResourceId(R.styleable.NavigationButton_icon, 0);
                if (iconResId != 0) {
                    iconIV.setImageResource(iconResId);
                }
                // TODO: iconTint Attribute
            } finally {
                a.recycle();
            }
        }
    }

    public void setTitle(String newTitle) {
        titleTV.setText(newTitle);
    }

    public void setSubtitle(String newSubtitle) {
        subtitleTV.setText(newSubtitle);
    }

    public void setIcon(int resId) {
        iconIV.setImageResource(resId);
    }

}
