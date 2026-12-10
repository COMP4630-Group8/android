package edu.uml.group8.tasktracker.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.databinding.FragmentWelcomeBinding;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.models.UserViewModel;

public class WelcomeFragment extends Fragment {
    private FragmentWelcomeBinding binding;
    private LoadingDialog loadingDialog;
    private Context context;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentWelcomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        // Get context
        if (getContext() != null)
            context = getContext();

        // View Model Init
        UserViewModel viewModel = new ViewModelProvider(this).get(UserViewModel.class);

        // Loading Dialog
        loadingDialog = new LoadingDialog(getContext(), R.color.brand_primary_emerald);

        // Text Inputs
        EditText displayNameET = binding.editTextWelcomeSetName;
        EditText fullNameET = binding.editTextWelcomeSetFullName;

        // New User button
        Button buttonWelcomeStart = binding.buttonWelcomeStart;
        buttonWelcomeStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String displayName = displayNameET.getText().toString();
                String fullName = fullNameET.getText().toString();
                if (displayName.isEmpty() || fullName.isEmpty()) {
                    Toast.makeText(requireContext(), context.getString(R.string.welcome_empty_text_field_error),
                            Toast.LENGTH_SHORT).show();
                } else {
                    loadingDialog.show();
                    viewModel.submitRegistration(displayName, fullName);
                }
            }
        });

        // Existing User button
        Button buttonWelcomeHasAnAccount = binding.buttonWelcomeHasAnAccount;
        buttonWelcomeHasAnAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(v).navigate(R.id.action_welcomeFragment_to_enterSecretKeyFragment);
            }
        });

        // View Model Setup

        viewModel.getKey().observe(getViewLifecycleOwner(), key -> {
            loadingDialog.dismiss();
            if (getView() != null) {
                NavDirections action = WelcomeFragmentDirections.actionWelcomeFragmentToSecretKeyFragment(key);
                Navigation.findNavController(getView()).navigate(action);
            }
        });

        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            loadingDialog.dismiss();
            if (message != null) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });


    }
}