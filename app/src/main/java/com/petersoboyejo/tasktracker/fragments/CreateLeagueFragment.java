package com.petersoboyejo.tasktracker.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.petersoboyejo.tasktracker.adapters.OnTaskCreationListener;
import com.petersoboyejo.tasktracker.adapters.TaskCreationAdapter;
import com.petersoboyejo.tasktracker.databinding.FragmentCreateLeagueBinding;
import com.petersoboyejo.tasktracker.models.TaskCreationItem;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class CreateLeagueFragment extends Fragment {

    private FragmentCreateLeagueBinding binding;

    private TaskCreationAdapter adapter;

    private TextView startDateEditText, endDateEditText, newTaskCount;
    private RecyclerView recyclerView;
    private Button addTaskButton;

    private DatePickerFragment startDatePicker, endDatePicker;
    private List<TaskCreationItem> newTasks;

    public CreateLeagueFragment() {}

    public static CreateLeagueFragment newInstance(String param1, String param2) {
        CreateLeagueFragment fragment = new CreateLeagueFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        startDateEditText = binding.startDateEditText;
        endDateEditText = binding.endDateEditText;
        newTaskCount = binding.newTasksCount;
        recyclerView = binding.rvTaskCreationItems;
        addTaskButton = binding.addTaskButton;

        startDatePicker = new DatePickerFragment("startDate", 0);
        endDatePicker = new DatePickerFragment("endDate", 30);

        // Init UI elements
        startDateEditText.setText(startDatePicker.getFormattedDate());
        endDateEditText.setText(endDatePicker.getFormattedDate());

        // RecyclerView and Adapter
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        newTasks = new ArrayList<>();
        newTasks.add(new TaskCreationItem()); // Add 1 default task card
        adapter = new TaskCreationAdapter(newTasks, new OnTaskCreationListener() {
            @Override
            public void onTaskTitleChanged(int position, String title) {
                newTasks.get(position).setTitle(title);
            }
            @Override
            public void onTaskDescriptionChanged(int position, String description) {
                newTasks.get(position).setDescription(description);
            }
            @Override
            public void onTaskPointsChanged(int position, int points) {
                // TODO
            }
            @Override
            public void onTaskImagePermsChanged(int position, boolean imagePerms) {
                newTasks.get(position).setAcceptsImage(imagePerms);
            }
            @Override
            public void onTaskRemoved(int position) {
                newTasks.remove(position);
                adapter.notifyItemRemoved(position);
                updateUI();
            }
        });
        recyclerView.setAdapter(adapter);

        // Listeners
        addTaskButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int insertPosition = newTasks.size();
                newTasks.add(insertPosition, new TaskCreationItem());
                adapter.notifyItemInserted(insertPosition);
                updateUI();
                // TODO: Scroll if possible after adding a task
            }
        });

        startDateEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startDatePicker.show(getParentFragmentManager(), "startDate");
            }
        });

        endDateEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                endDatePicker.show(getParentFragmentManager(), "endDate");
            }
        });

        getParentFragmentManager().setFragmentResultListener("startDate", this, (requestKey, bundle) -> {
            String dateResult = bundle.getString("selectedDate");
            if (dateResult != null) {
                startDateEditText.setText(dateResult);
            }
        });

        getParentFragmentManager().setFragmentResultListener("endDate", this, (requestKey, bundle) -> {
            String dateResult = bundle.getString("selectedDate");
            if (dateResult != null) {
                endDateEditText.setText(dateResult);
            }
        });

        updateUI();

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentCreateLeagueBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    private void updateUI() {
        // Refresh everything in the Recycler View starting from position 0
        adapter.notifyItemRangeChanged(0, newTasks.size());
        newTaskCount.setText(String.format("Tasks (%d)", newTasks.size()));
    }

}