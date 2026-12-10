package edu.uml.group8.tasktracker.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

import edu.uml.group8.tasktracker.AppPreferences;
import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.SetupActivity;
import edu.uml.group8.tasktracker.api.models.Summary;
import edu.uml.group8.tasktracker.api.models.UserSummary;
import edu.uml.group8.tasktracker.databinding.FragmentProfileBinding;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.models.UserViewModel;

public class ProfileFragment extends Fragment {

    private LoadingDialog loadingDialog;
    private UserSummary summary;
    private FragmentProfileBinding binding;
    private Context context;


    public ProfileFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        // Get context
        if (getContext() != null)
            context = getContext();

        // View Model Setup
        UserViewModel viewModel = new ViewModelProvider(this).get(UserViewModel.class);

        // Loading Dialog Init
        loadingDialog = new LoadingDialog(getContext(), R.color.brand_primary_emerald);
        loadingDialog.show();

        // Bindings


        // View Model Listeners

        viewModel.getUserSummary().observe(getViewLifecycleOwner(), summary -> {
            loadingDialog.dismiss();
            if (summary != null) {
                this.summary = summary;
                updateUI();
            }
        });

        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            loadingDialog.dismiss();
            if (message != null) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });

        // Toolbar Config
        MenuHost menuHost = requireActivity();
        menuHost.addMenuProvider(new MenuProvider() {
            @Override
            public void onCreateMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
                menuInflater.inflate(R.menu.menu_profile, menu);
            }
            @Override
            public boolean onMenuItemSelected(@NonNull MenuItem menuItem) {
                if (getContext() != null) {
                    new MaterialAlertDialogBuilder(getContext(), R.style.CustomAlertDialogTheme)
                            .setBackground(ContextCompat.getDrawable(requireContext(), R.drawable.rounded_edittext))
                            .setMessage(context.getString(R.string.profile_sign_out_confirm_prompt))
                            .setPositiveButton(context.getString(R.string.profile_sign_out_confirm_yes),
                                    (dialog, which) -> {
                                AppPreferences.setAuthToken(getContext(), null);
                                AppPreferences.setAuthExp(getContext(), null);
                                Intent intent = new Intent(requireContext(), SetupActivity.class);
                                startActivity(intent);
                            })
                            .setNegativeButton(context.getString(R.string.profile_sign_out_confirm_no),
                                    (dialog, which) -> dialog.dismiss())
                            .show();
                }
                return menuItem.getItemId() == R.id.action_logout;
            }
        }, getViewLifecycleOwner(), Lifecycle.State.RESUMED);

        // Fetch
        viewModel.loadUserSummary();

    }

    private void updateUI() {

        LinearLayout emptyHistoryLL = binding.emptyHistoryLL;
        RecyclerView rvSummaries = binding.rvSummaries;
        TextView historyHeader = binding.historyHeader;

        TextView fullName = binding.profileFragmentFullName;
        TextView displayName = binding.profileFragmentDisplayName;
        TextView joinDate = binding.profileFragmentJoinDate;

        TextView completedLeaguesCount = binding.profileFragmentCompletedLeagues;
        TextView completedTasksCount = binding.profileFragmentCompletedTasks;
        TextView pointsEarned = binding.profileFragmentPointsEarned;

        fullName.setText(summary.getFullName());
        displayName.setText(summary.displayName);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM, d yyyy", Locale.ENGLISH);
        String formattedDate = summary.getDateCreated().format(formatter); // "December, 12 2026"
        joinDate.setText(formattedDate);

        if (summary != null) {

            completedLeaguesCount.setText(String.valueOf(summary.getSummaries().size()));
            int completedTasks = 0;
            for (int i = 0; i < summary.getSummaries().size(); i++) {
                Summary s = summary.getSummaries().get(i);
                completedTasks += s.getTasksCompleted();
            }
            completedTasksCount.setText(String.valueOf(completedTasks));
            pointsEarned.setText(String.valueOf(summary.getPointsEarned()));

            // Handle empty RV
            if (summary.getSummaries().isEmpty()) {
                emptyHistoryLL.setVisibility(View.VISIBLE);
                rvSummaries.setVisibility(View.GONE);
                historyHeader.setVisibility(View.GONE);
            } else {
                emptyHistoryLL.setVisibility(View.GONE);
                rvSummaries.setVisibility(View.VISIBLE);
                historyHeader.setVisibility(View.VISIBLE);
            }
        }

    }

}