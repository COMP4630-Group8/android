package edu.uml.group8.tasktracker.fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import edu.uml.group8.tasktracker.MainActivity;
import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.databinding.FragmentEnterSecretKeyBinding;
import edu.uml.group8.tasktracker.databinding.FragmentSecretKeyBinding;

public class EnterSecretKeyFragment extends Fragment {
    private FragmentEnterSecretKeyBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentEnterSecretKeyBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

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
                // TODO: Validate secret key
                assert getActivity() != null;
                Intent intent = new Intent(getActivity().getApplicationContext(), MainActivity.class);
                startActivity(intent);
            }
        });
    }
}