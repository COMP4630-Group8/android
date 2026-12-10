package edu.uml.group8.tasktracker.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.api.models.TaskCreationItem;

import java.util.List;

public class TaskCreationAdapter extends RecyclerView.Adapter<TaskCreationAdapter.TaskCreationHolder> {

    private final List<TaskCreationItem> tasks;
    private final OnTaskCreationListener listener;
    private Context context;

    public TaskCreationAdapter(List<TaskCreationItem> tasks, OnTaskCreationListener listener) {
        this.tasks = tasks;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskCreationHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.task_creation_card, parent, false);
        return new TaskCreationHolder(view, listener);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull TaskCreationHolder holder, int position) {
        if (holder.itemView.getContext() != null)
            context = holder.itemView.getContext();

        TaskCreationItem task = tasks.get(position);
        holder.title.setText(task.getTitle());
        holder.description.setText(task.getDescription());
        holder.imagePerms.setChecked(task.isAcceptsImage());
        holder.taskCount.setText(context.getString(R.string.task_creation_card_task_num, position + 1));
        holder.newTaskPoints.setText(context.getString(R.string.task_creation_card_points, task.getPoints()));
        if (tasks.size() == 1) {
            holder.removeNewTaskButton.setVisibility(View.INVISIBLE);
        } else {
            holder.removeNewTaskButton.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    static class TaskCreationHolder extends RecyclerView.ViewHolder {
        TextView taskCount, newTaskPoints;
        EditText title, description;
        Button removeNewTaskButton, subtractPointsButton, increasePointsButton;
        CheckBox imagePerms;
        public TaskCreationHolder(@NonNull View itemView, OnTaskCreationListener listener) {

            super(itemView);

            // View definitions
            title = itemView.findViewById(R.id.newTaskTitle);
            description = itemView.findViewById(R.id.newTaskDescription);
            imagePerms = itemView.findViewById(R.id.newTaskUploadPerms);
            taskCount = itemView.findViewById(R.id.taskCount);
            removeNewTaskButton = itemView.findViewById(R.id.removeNewTaskButton);

            newTaskPoints = itemView.findViewById(R.id.newTaskPoints);
            subtractPointsButton = itemView.findViewById(R.id.subtractPointsButton);
            increasePointsButton = itemView.findViewById(R.id.increasePointsButton);

            // Button Listeners
            increasePointsButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int currentPosition = getBindingAdapterPosition();
                    if (currentPosition != RecyclerView.NO_POSITION && listener != null) {
                        listener.onTaskPointsIncreased(currentPosition);
                    }
                }
            });

            subtractPointsButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int currentPosition = getBindingAdapterPosition();
                    if (currentPosition != RecyclerView.NO_POSITION && listener != null) {
                        listener.onTaskPointsDecreased(currentPosition);
                    }
                }
            });

            removeNewTaskButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int currentPosition = getBindingAdapterPosition();
                    if (currentPosition != RecyclerView.NO_POSITION && listener != null) {
                        listener.onTaskRemoved(currentPosition);
                    }
                }
            });

            // Text Watchers for title and description
            title.addTextChangedListener(new TextWatcher() {
                @Override
                public void afterTextChanged(Editable s) {}
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    int currentPosition = getBindingAdapterPosition();
                    if (currentPosition != RecyclerView.NO_POSITION && listener != null) {
                        listener.onTaskTitleChanged(currentPosition, s.toString());
                    }
                }
            });
            description.addTextChangedListener(new TextWatcher() {
                @Override
                public void afterTextChanged(Editable s) {}
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    int currentPosition = getBindingAdapterPosition();
                    if (currentPosition != RecyclerView.NO_POSITION && listener != null) {
                        listener.onTaskDescriptionChanged(currentPosition, s.toString());
                    }
                }
            });

            // Other listeners
            imagePerms.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton view, boolean isChecked) {
                    int currentPosition = getBindingAdapterPosition();
                    if (currentPosition != RecyclerView.NO_POSITION && listener != null) {
                        listener.onTaskImagePermsChanged(currentPosition, isChecked);
                    }
                }
            });


        }
    }

}
