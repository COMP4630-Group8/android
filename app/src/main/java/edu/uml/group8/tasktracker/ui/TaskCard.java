package edu.uml.group8.tasktracker.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.api.models.Task;

public class TaskCard extends MaterialCardView {

    // Custom Interface for when the submit button is clicked
    public interface OnTaskCardActionListener {
        void onSubmitButtonClicked(TaskCard card);
    }

    private OnTaskCardActionListener listener;
    private final TextView taskTitle;
    private final TextView leagueName;
    private final TextView taskDescription;
    private final Button submitButton;
    private final Chip rewardChip;
    private final ConstraintLayout taskCardPhotoRequirementCL;
    private Context context;

    public TaskCard(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);

        // Get context
        if (getContext() != null)
            context = getContext();

        // Inflate
        LayoutInflater.from(context).inflate(R.layout.task_card, this, true);

        // Set Colors
        setCardBackgroundColor(ContextCompat.getColor(context, R.color.md_theme_dark_surfaceContainerLow));
        setStrokeColor(ContextCompat.getColor(context, R.color.md_theme_dark_outlineVariant));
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
        taskTitle = findViewById(R.id.submissionUserNameTV);
        leagueName = findViewById(R.id.taskCardLeagueName);
        taskDescription = findViewById(R.id.submissionSummaryTV);
        submitButton = findViewById(R.id.taskCardSubmitButton);
        taskCardPhotoRequirementCL = findViewById(R.id.taskCardPhotoRequirementCL);
        rewardChip = findViewById(R.id.submissionRewardChip);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onSubmitButtonClicked(TaskCard.this);
                }
            }
        });

        // Handle XML attr defined in res/values/attrs.xml
        setupAttributes(context, attrs);

    }

    public void setOnTaskCardActionListener(@Nullable OnTaskCardActionListener listener) {
        this.listener = listener;
    }

    public void setup(Task task) {
        setTaskTitle(task.getTitle());
        setTaskDescription(task.getDescription());
        setLeagueName(task.getLeagueTitle());
        setPoints(task.getPoints());
        setAcceptsImage(task.isAcceptsImage());
    }

    public void setTaskTitle(String title) {
        taskTitle.setText(title);
    }

    public void setTaskDescription(String description) {
        taskDescription.setText(description);
    }

    public void setLeagueName(String name) {
        leagueName.setText(name);
    }

    public void setPoints(int pts) {
        rewardChip.setText(context.getString(R.string.participants_card_item_points, pts));
    }

    public void hideLeagueName() {
        leagueName.setVisibility(View.GONE);
    }

    public void showLeagueName() {
        leagueName.setVisibility(View.VISIBLE);
    }

    public void hideSubmitButton() {
        submitButton.setVisibility(View.GONE);
    }

    public void showSubmitButton() {
        submitButton.setVisibility(View.VISIBLE);
    }

    public void setAcceptsImage(boolean val) {
        if (val) {
            taskCardPhotoRequirementCL.setVisibility(View.VISIBLE);
        } else {
            taskCardPhotoRequirementCL.setVisibility(View.GONE);
        }
    }

    private void setupAttributes(Context context, @Nullable AttributeSet attrs) {
        if (attrs != null) {
            TypedArray a = context.obtainStyledAttributes(attrs, R.styleable.TaskCard);
            try {

                // taskTitle (string)
                String taskTitleAttr = a.getString(R.styleable.TaskCard_taskTitle);
                if (taskTitleAttr != null) {
                    taskTitle.setText(taskTitleAttr);
                }

                // taskDescription (string)
                String taskDescriptionAttr = a.getString(R.styleable.TaskCard_taskDescription);
                if (taskDescriptionAttr != null) {
                    taskDescription.setText(taskDescriptionAttr);
                }

                // leagueName (string)
                String leagueNameAttr = a.getString(R.styleable.TaskCard_leagueName);
                if (leagueNameAttr != null) {
                    leagueName.setText(leagueNameAttr);
                }

                // taskPoints (int)
                int taskPointsAttr = a.getInt(R.styleable.TaskCard_taskPoints, 0);
                rewardChip.setText(context.getString(R.string.participants_card_item_points,
                        taskPointsAttr));

                // acceptsImage (boolean)
                boolean acceptsImageAttr = a.getBoolean(R.styleable.TaskCard_acceptsImage, false);
                if (!acceptsImageAttr) {
                    taskCardPhotoRequirementCL.setVisibility(View.GONE);
                }

            } finally {
                a.recycle();
            }
        }
    }

}
