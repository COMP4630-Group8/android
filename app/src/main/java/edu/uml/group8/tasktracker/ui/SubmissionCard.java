package edu.uml.group8.tasktracker.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.api.models.Submission;

public class SubmissionCard extends MaterialCardView {

    public interface OnSubmissionCardActionListener {
        void onViewTaskButtonClicked(SubmissionCard card);
    }

    private SubmissionCard.OnSubmissionCardActionListener listener;

    private TextView displayNameTV, taskNameTV, leagueNameTV, summaryTV, timeTV;
    private Button viewTaskButton;
    private Chip rewardChip;

    public SubmissionCard(Context context, AttributeSet attrs) {
        super(context, attrs);
        // Inflate
        LayoutInflater.from(context).inflate(R.layout.submission_card, this, true);

        setStrokeColor(ContextCompat.getColor(context, R.color.md_theme_dark_outlineVariant));
        setCardBackgroundColor(ContextCompat.getColor(context, R.color.md_theme_dark_surfaceContainerLow));
        // Set Corner Radius to 16dp
        setRadius(TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                16f,
                getResources().getDisplayMetrics()
        ));
        // Set Stroke Width to 1dp
        setStrokeWidth((int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                1f,
                getResources().getDisplayMetrics()
        ));

        // Define Internal Views
        displayNameTV = findViewById(R.id.submissionUserNameTV);
        taskNameTV = findViewById(R.id.submissionTaskNameTV);
        leagueNameTV = findViewById(R.id.submissionLeagueNameTV);
        summaryTV = findViewById(R.id.submissionSummaryTV);
        timeTV = findViewById(R.id.submissionTimeTV);
        viewTaskButton = findViewById(R.id.submissionViewTaskButton);
        rewardChip = findViewById(R.id.submissionRewardChip);

        viewTaskButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onViewTaskButtonClicked(SubmissionCard.this);
                }
            }
        });

        // Handle XML attr defined in res/values/attrs.xml
        setupAttributes(context, attrs);

    }

    public void setOnSubmissionCardActionListener(@Nullable OnSubmissionCardActionListener listener) {
        this.listener = listener;
    }

    void setup(Submission s) {
        setDisplayName(s.getUser().getDisplayName());
        setTaskName(s.getTask().getTitle());
        setSummary(s.getSummary());
        setTime("1hr"); // TODO have it fetch the actual time ago value
        setReward(s.getTask().getPoints());
    }

    void setDisplayName(String displayName) {
        displayNameTV.setText(displayName);
    }

    void setTaskName(String taskName) {
        taskNameTV.setText(taskName);
    }

    void setSummary(String summary) {
        summaryTV.setText(summary);
    }

    void setTime(String time) {
        timeTV.setText(String.format("Submitted %s ago", time));
    }

    void setReward(int points) {
        rewardChip.setText(String.format("+ %dpts", points));
    }

    void showLeagueName(boolean show) {
        if (show) {
            leagueNameTV.setVisibility(View.VISIBLE);
        } else {
            leagueNameTV.setVisibility(View.GONE);
        }
    }

    private void setupAttributes(Context context, @Nullable AttributeSet attrs) {
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.SubmissionCard);
            try {

                // submissionDisplayName (string)
                String displayNameAttr = a.getString(R.styleable.SubmissionCard_submissionDisplayName);
                if (displayNameAttr != null) {
                    displayNameTV.setText(displayNameAttr);
                }

                // submissionTaskName (String)
                String taskNameAttr = a.getString(R.styleable.SubmissionCard_submissionTaskName);
                if (taskNameAttr != null) {
                    taskNameTV.setText(taskNameAttr);
                }

                // submissionLeagueName (String)
                String leagueNameAttr = a.getString(R.styleable.SubmissionCard_submissionLeagueName);
                if (leagueNameAttr != null) {
                    leagueNameTV.setText(leagueNameAttr);
                }

                // submissionSummary (String)
                String summaryAttr = a.getString(R.styleable.SubmissionCard_submissionSummary);
                if (summaryAttr != null) {
                    summaryTV.setText(summaryAttr);
                }

                // submissionTime (String)
                String timeAttr = a.getString(R.styleable.SubmissionCard_submissionTime);
                if (timeAttr != null) {
                    timeTV.setText(timeAttr);
                }

                // submissionReward (int)
                int rewardAttr = a.getInt(R.styleable.SubmissionCard_submissionReward, 0);
                if (rewardAttr != -1) {
                    timeTV.setText(rewardAttr);
                }

                // showLeagueName (boolean)
                boolean showLeagueNameAttr = a.getBoolean(R.styleable.SubmissionCard_showLeagueName, false);
                if (showLeagueNameAttr) {
                    leagueNameTV.setVisibility(View.GONE);
                }

            } finally {
                a.recycle();
            }
        }
    }

}
