package edu.uml.group8.tasktracker.fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;

import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import edu.uml.group8.tasktracker.AppPreferences;
import edu.uml.group8.tasktracker.MainActivity;
import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.SetupActivity;
import edu.uml.group8.tasktracker.databinding.FragmentSettingsBinding;
import edu.uml.group8.tasktracker.databinding.FragmentWelcomeBinding;
import edu.uml.group8.tasktracker.dialogs.JoinLeagueDialog;

public class SettingsFragment extends Fragment {

    private FragmentSettingsBinding binding;

    public SettingsFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        // Toolbar Config
        MenuHost menuHost = requireActivity();
        menuHost.addMenuProvider(new MenuProvider() {
            @Override
            public void onCreateMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
                menuInflater.inflate(R.menu.menu_profile, menu);
            }
            @Override
            public boolean onMenuItemSelected(@NonNull MenuItem menuItem) {
                // TODO: finishing touch, add a confirm dialog
                AppPreferences.setAuthToken(getContext(), null);
                AppPreferences.setAuthExp(getContext(), null);
                Intent intent = new Intent(requireContext(), SetupActivity.class);
                startActivity(intent);
                return menuItem.getItemId() == R.id.action_join_league;
            }
        }, getViewLifecycleOwner(), Lifecycle.State.RESUMED);

    }
}