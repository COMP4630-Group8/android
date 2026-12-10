package edu.uml.group8.tasktracker.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import edu.uml.group8.tasktracker.MainActivity;
import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.databinding.FragmentEnterSecretKeyBinding;
import edu.uml.group8.tasktracker.databinding.FragmentSecretKeyBinding;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.models.UserViewModel;

public class EnterSecretKeyFragment extends Fragment {

    private LoadingDialog loadingDialog;
    private FragmentEnterSecretKeyBinding binding;

    private Context context;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentEnterSecretKeyBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        // Get context
        if (getContext() != null)
            context = getContext();

        // View Model Init
        UserViewModel viewModel = new ViewModelProvider(this).get(UserViewModel.class);

        // Loading Dialog Init
        loadingDialog = new LoadingDialog(getContext(), R.color.brand_primary_emerald);

        // Text Inputs
        EditText displayNameET = binding.editTextEnterDisplayName;
        EditText secretKeyET = binding.editTextEnterSecretKey;

        // Back button
        Button buttonEnterSecretKeyBack = binding.buttonEnterSecretKeyBack;
        buttonEnterSecretKeyBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Navigation.findNavController(v).navigate(R.id.action_enterSecretKeyFragment_to_welcomeFragment);
            }
        });

        // Submit name & key button
        Button buttonEnterSecretKeySubmit = binding.buttonEnterSecretKeySubmit;
        buttonEnterSecretKeySubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String displayName = displayNameET.getText().toString();
                String secretKey = secretKeyET.getText().toString();
                viewModel.submitLogin(displayName, secretKey);
            }
        });

        // Event Emission for Successful Login
        viewModel.getLoginStatus().observe(getViewLifecycleOwner(), status -> {
            loadingDialog.dismiss();
            if (status && getActivity() != null) {
                Toast.makeText(requireContext(), context.getString(R.string.enter_secret_key_success),
                        Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(getActivity().getApplicationContext(), MainActivity.class);
                startActivity(intent);
            }
        });

        // Event Emission for Login Error(s)
        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            loadingDialog.dismiss();
            if (message != null) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });

    }
}