package edu.uml.group8.tasktracker.fragments;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;

import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.databinding.FragmentSubmitBinding;

public class SubmitFragment extends Fragment {
    private FragmentSubmitBinding binding;

    // Fragment Arguments
    private int originTab;
    private boolean acceptsImage;
    private String taskID, taskTitle, leagueTitle;

    // UI
    private EditText notes;
    private Button actionButton, selectImageButton;
    private ImageView imagePreview;
    private LinearLayout imageUploadLL;
    private TextView imageHint, notesHeader;

    private final ActivityResultLauncher<Intent> pickSingleImageLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(), result -> {
            if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                Uri singleImageUri = result.getData().getData();
                if (singleImageUri != null && imagePreview != null) {
                    imagePreview.setImageURI(singleImageUri);
                    imageHint.setVisibility(View.GONE);
                }
            } else {
                // Use requireContext() instead of 'this' inside a Fragment
                Toast.makeText(requireContext(), "No image selected", Toast.LENGTH_SHORT).show();
            }
    });

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSubmitBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        // Load navigation args
        if (getArguments() != null) {
            SubmitFragmentArgs args = SubmitFragmentArgs.fromBundle(getArguments());
            originTab = args.getOriginTab();
            taskID = args.getTaskID();
            taskTitle = args.getTaskTitle();
            leagueTitle = args.getLeagueName();
            acceptsImage = args.getRequiresImage();
        }
        // Toolbar setup
        AppCompatActivity activity = (AppCompatActivity) requireActivity();
        if (activity.getSupportActionBar() != null) {
            activity.getSupportActionBar().setSubtitle(String.format("%s", taskTitle));
        }
        // Bindings
        notes = binding.newSubmissionNotesET;
        actionButton = binding.newSubmissionActionButton;
        selectImageButton = binding.newSubmissionSelectImageButton;
        imagePreview = binding.newSubmissionImageView;
        imageUploadLL = binding.submitImageLL;
        imageHint = binding.noImageSelectedHint;
        notesHeader = binding.newSubmissionNotesHeader;

        // Hide image upload card if task does not require it
        if (!acceptsImage) {
            imageUploadLL.setVisibility(View.GONE);
        } else {
            notesHeader.setText("Notes (Optional)");
            selectImageButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MediaStore.ACTION_PICK_IMAGES);
                    intent.setType("image/*"); // Restrict to images only (excludes videos)
                    pickSingleImageLauncher.launch(intent);
                }
            });
        }

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // remove subtitle from fragment once left
        AppCompatActivity activity = (AppCompatActivity) requireActivity();
        if (activity.getSupportActionBar() != null) {
            activity.getSupportActionBar().setSubtitle(null);
        }
    }

}