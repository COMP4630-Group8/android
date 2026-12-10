package edu.uml.group8.tasktracker.fragments;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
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
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.models.LeagueViewModel;
import edu.uml.group8.tasktracker.models.SubmissionViewModel;

public class SubmitFragment extends Fragment {
    private FragmentSubmitBinding binding;

    // Fragment Arguments
    private int originTab;
    private boolean acceptsImage;
    private String taskID, taskTitle, leagueTitle, leagueID;

    // UI
    private EditText notes;
    private Button actionButton, selectImageButton;
    private ImageView imagePreview;
    private LinearLayout imageUploadLL;
    private TextView imageHint, notesHeader;
    private LoadingDialog loadingDialog;
    private Uri imageURI;
    private Context context;

    private final ActivityResultLauncher<Intent> pickSingleImageLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(), result -> {
            if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                imageURI = result.getData().getData();
                if (imageURI != null && imagePreview != null) {
                    imagePreview.setImageURI(imageURI);
                    imageHint.setVisibility(View.GONE);
                }
            } else {
                Toast.makeText(requireContext(), context.getString(R.string.submit_no_image),
                        Toast.LENGTH_SHORT).show();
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
            leagueID = args.getLeagueID();
        }
        // Get context
        if (getContext() != null)
            context = getContext();
        // Toolbar setup
        AppCompatActivity activity = (AppCompatActivity) requireActivity();
        if (activity.getSupportActionBar() != null) {
            activity.getSupportActionBar().setSubtitle(String.format("%s", taskTitle));
        }
        // Loading Dialog
        loadingDialog = new LoadingDialog(getContext(), R.color.brand_primary_emerald);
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
            notesHeader.setText(context.getString(R.string.submit_notes));
            selectImageButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MediaStore.ACTION_PICK_IMAGES);
                    intent.setType("image/*"); // Restrict to images only (excludes videos)
                    pickSingleImageLauncher.launch(intent);
                }
            });
        }

        SubmissionViewModel viewModel = new ViewModelProvider(this).get(SubmissionViewModel.class);
        viewModel.getCreatedSubmission().observe(getViewLifecycleOwner(), submission -> {
            loadingDialog.dismiss();
            Toast.makeText(requireContext(), context.getString(R.string.submit_success),
                    Toast.LENGTH_SHORT).show();
            Navigation.findNavController(view).navigateUp();
        });

        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            loadingDialog.dismiss();
            if (message != null) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });

        actionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadingDialog.show();
                viewModel.createSubmission(leagueID, taskID, notes.getText().toString(), imageURI);
            }
        });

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