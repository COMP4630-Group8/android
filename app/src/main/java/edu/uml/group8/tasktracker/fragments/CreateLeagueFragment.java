package edu.uml.group8.tasktracker.fragments;

import static java.util.concurrent.Executors.newSingleThreadExecutor;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.adapters.OnTaskCreationListener;
import edu.uml.group8.tasktracker.adapters.TaskCreationAdapter;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.Utils;
import edu.uml.group8.tasktracker.api.models.CreateLeagueRequest;
import edu.uml.group8.tasktracker.api.models.League;
import edu.uml.group8.tasktracker.databinding.FragmentCreateLeagueBinding;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.api.models.TaskCreationItem;

import org.json.JSONException;

import java.util.ArrayList;
import java.util.List;

public class CreateLeagueFragment extends Fragment {

    private FragmentCreateLeagueBinding binding;

    private TaskCreationAdapter adapter;
    private NestedScrollView scrollView;

    private EditText newLeagueNameEditText;
    private TextView startDateEditText, endDateEditText, newTaskCount;
    private RecyclerView recyclerView;
    private Button addTaskButton;

    private DatePickerFragment startDatePicker, endDatePicker;
    private List<TaskCreationItem> newTasks;
    private LoadingDialog loadingDialog;
    private int originTab;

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

        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            CreateLeagueFragmentArgs args = CreateLeagueFragmentArgs.fromBundle(getArguments());
            originTab = args.getOriginTab();
        }

        // Alert Dialog Init
        loadingDialog = new LoadingDialog(getContext(), R.color.brand_primary_emerald);
        // Toolbar Config
        MenuHost menuHost = requireActivity();
        menuHost.addMenuProvider(new MenuProvider() {
            @Override
            public void onCreateMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
                menuInflater.inflate(R.menu.menu_create_league, menu);
            }
            @Override
            public boolean onMenuItemSelected(@NonNull MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.action_submit) {
                    CreateLeagueRequest request = new CreateLeagueRequest(
                            newLeagueNameEditText.getText().toString(),
                            startDatePicker.getDate(),
                            endDatePicker.getDate(),
                            newTasks
                    );
                    try {
                        Utils.logJson("JSON", request.toJSON().toString());
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                    submitForm(request);
                    return true;
                }
                return false;
            }
        }, getViewLifecycleOwner(), Lifecycle.State.RESUMED);

        newLeagueNameEditText = binding.newLeagueNameEditText;
        startDateEditText = binding.startDateEditText;
        endDateEditText = binding.endDateEditText;
        newTaskCount = binding.newTasksCount;
        recyclerView = binding.rvTaskCreationItems;
        addTaskButton = binding.addTaskButton;
        scrollView = binding.createLeagueScrollView;

        startDatePicker = new DatePickerFragment("startDate", 0);
        endDatePicker = new DatePickerFragment("endDate", 30);

        // Init UI elements
        startDateEditText.setText(startDatePicker.getFormattedDate());
        endDateEditText.setText(endDatePicker.getFormattedDate());

        // RecyclerView and Adapter
        newTasks = new ArrayList<>();
        newTasks.add(new TaskCreationItem()); // Add 1 default task card
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        if (recyclerView.getItemAnimator() instanceof SimpleItemAnimator) {
            ((SimpleItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        }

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
            public void onTaskPointsDecreased(int position) {
                int currentPoints = newTasks.get(position).getPoints();
                newTasks.get(position).setPoints(currentPoints - 50);
                adapter.notifyItemChanged(position);
            }
            @Override
            public void onTaskPointsIncreased(int position) {
                int currentPoints = newTasks.get(position).getPoints();
                newTasks.get(position).setPoints(currentPoints + 50);
                adapter.notifyItemChanged(position);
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
                scrollView.post(() -> {
                    scrollView.fullScroll(View.FOCUS_DOWN);
                });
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

    private void submitForm(CreateLeagueRequest request) {
        Client api = new Client(getContext());
        loadingDialog.show();
        newSingleThreadExecutor().execute(new Runnable() {
            @Override
            public void run() {
                try {
                    League createdLeague = api.createLeague(request);
                    new android.os.Handler(android.os.Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            CreateLeagueFragmentDirections.ActionCreateLeagueFragmentToLeagueDetailsFragment action =
                                    CreateLeagueFragmentDirections.actionCreateLeagueFragmentToLeagueDetailsFragment(createdLeague.getId(), originTab);
                            loadingDialog.dismiss();
                            if (isAdded() && getView() != null) {
                                Navigation.findNavController(getView()).navigate(action);
                            }
                        }
                    });
                } catch (JSONException | RuntimeException e) {
                    new android.os.Handler(android.os.Looper.getMainLooper()).post(new Runnable() {
                        @Override
                        public void run() {
                            loadingDialog.dismiss();
                            Toast.makeText(getContext(), "An error occured while trying to complete your request.", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });
    }

}