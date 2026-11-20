package edu.uml.group8.tasktracker.adapters;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Collections;
import java.util.List;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.api.models.Task;
import edu.uml.group8.tasktracker.ui.TaskCard;

public class TasksAdapter extends RecyclerView.Adapter<TasksAdapter.TasksHolder> {

    public interface OnTasksListener {
        void onPostSubmissionClicked(int position);
    }

    private static List<Task> tasks = Collections.emptyList();
    private final OnTasksListener listener;
    private final String leagueName;
    public TasksAdapter(List<Task> tasks, String leagueName, OnTasksListener listener) {
        this.leagueName = leagueName;
        this.tasks = tasks;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TasksHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.task_card_item, parent, false);
        return new TasksHolder(view, listener);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(@NonNull TasksHolder holder, int position) {
        Task task = tasks.get(position);
        holder.tc.setup(task, "leagueName");
        if (leagueName == null) {
            holder.tc.hideLeagueName();
        }
        if (task.isCompleted()) {
            holder.tc.hideSubmitButton();
        }
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    static class TasksHolder extends RecyclerView.ViewHolder {
        TaskCard tc;
        public TasksHolder(@NonNull View itemView, OnTasksListener listener) {
            super(itemView);
            tc = itemView.findViewById(R.id.taskCardItem);
            tc.setOnTaskCardActionListener(new TaskCard.OnTaskCardActionListener() {
                @Override
                public void onSubmitButtonClicked(TaskCard card) {
                    int currentPosition = getBindingAdapterPosition();
                    if (currentPosition != RecyclerView.NO_POSITION && listener != null) {
                        listener.onPostSubmissionClicked(currentPosition);
                    }
                }
            });
        }
    }

}