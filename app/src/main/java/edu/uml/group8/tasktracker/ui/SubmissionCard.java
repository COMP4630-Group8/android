package edu.uml.group8.tasktracker.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;

import com.bumptech.glide.Glide;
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
    private ImageView submissionImageView;
    private CardView imageCardView;
    private Chip rewardChip;
    private Context context;

    public SubmissionCard(Context context, AttributeSet attrs) {
        super(context, attrs);

        // Get context
        if (getContext() != null)
            context = getContext();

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
        submissionImageView = findViewById(R.id.submissionImageView);
        imageCardView = findViewById(R.id.imageCardView);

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

    public void setup(Submission s) {
        setDisplayName(s.getUser().getDisplayName());
        setTaskName(s.getTask().getTitle());
        setLeagueName(s.getTask().getLeagueTitle());
        setTime("1hr"); // TODO have it fetch the actual time ago value
        setReward(s.getTask().getPoints());
        // Conditional Rendering for ImageView
        if (s.getImageURL() != null) {
            showImage(true);
            setImageByURL(s.getImageURL());
        } else {
            showImage(false);
        }
        // Conditional for displaying TV
        if (s.getSummary() != null) {
            showSummary(true);
            setSummary(s.getSummary());
        } else {
            showSummary(false);
        }
    }

    public void setImageByURL(String url) {
        Glide.with(this).load(url).into(submissionImageView);
    }

    public void setDisplayName(String displayName) {
        displayNameTV.setText(displayName);
    }

    public void setLeagueName(String leagueName) {
        leagueNameTV.setText(leagueName);
    }

    public void setTaskName(String taskName) {
        taskNameTV.setText(taskName);
    }

    public void setSummary(String summary) {
        summaryTV.setText(summary);
    }

    public void setTime(String time) {
        timeTV.setText(context.getString(R.string.submission_card_submitted_hrs_ago, time));
    }

    public void setReward(int points) {
        rewardChip.setText(context.getString(R.string.participants_card_item_points, points));
    }

    public void showLeagueName(boolean show) {
        if (show) {
            leagueNameTV.setVisibility(View.VISIBLE);
        } else {
            leagueNameTV.setVisibility(View.GONE);
        }
    }

    public void showReward(boolean show) {
        if (show) {
            rewardChip.setVisibility(View.VISIBLE);
        } else {
            rewardChip.setVisibility(View.GONE);
        }
    }

    public void showImage(boolean show) {
        if (show) {
            imageCardView.setVisibility(View.VISIBLE);
        } else {
            imageCardView.setVisibility(View.GONE);
        }
    }

    public void showSummary(boolean show) {
        if (show) {
            summaryTV.setVisibility(View.VISIBLE);
        } else {
            summaryTV.setVisibility(View.GONE);
        }
    }

    public void showTaskDetailsButton(boolean show) {
        if (show) {
            viewTaskButton.setVisibility(View.VISIBLE);
        } else {
            viewTaskButton.setVisibility(View.GONE);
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
                    timeTV.setText(context.getString(R.string.submission_card_submitted_hrs_ago, timeAttr));
                }

                // submissionReward (int)
                int rewardAttr = a.getInt(R.styleable.SubmissionCard_submissionReward, -1);
                if (rewardAttr != -1) {
                    timeTV.setText(rewardAttr);
                }

                // showLeagueName (boolean)
                boolean showLeagueNameAttr = a.getBoolean(R.styleable.SubmissionCard_showLeagueName, false);
                if (showLeagueNameAttr) {
                    leagueNameTV.setVisibility(View.VISIBLE);
                } else {
                    leagueNameTV.setVisibility(View.GONE);
                }

            } finally {
                a.recycle();
            }
        }
    }

}
