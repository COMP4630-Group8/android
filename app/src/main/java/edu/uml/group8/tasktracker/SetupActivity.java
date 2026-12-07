package edu.uml.group8.tasktracker;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.databinding.ActivitySetupBinding;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.fragments.WelcomeFragmentDirections;
import edu.uml.group8.tasktracker.models.UserViewModel;

public class SetupActivity extends AppCompatActivity {

    // UI elements
    private LoadingDialog loadingDialog;

    private ActivitySetupBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // Top bar setup
        EdgeToEdge.enable(
                this,
                SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
                SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        );

        super.onCreate(savedInstanceState);

        // Setup View Binding
        binding = ActivitySetupBinding.inflate(getLayoutInflater());
        View rootView = binding.getRoot();
        setContentView(rootView);

        // Loading Dialog
        loadingDialog = new LoadingDialog(this, R.color.brand_primary_emerald);

        // Auth Check
        String savedAuthKey = AppPreferences.getAuthToken(this);
        UserViewModel viewModel = new ViewModelProvider(this).get(UserViewModel.class);

        if (savedAuthKey != null) {
            loadingDialog.show();
            viewModel.loadUserSummary();
        }

        // Successful Auth Check
        viewModel.getUserSummary().observe(this, summary -> {
            loadingDialog.dismiss();
            Intent intent = new Intent(SetupActivity.this, MainActivity.class);
            startActivity(intent);
        });

        // Listen for any error while doing an auth check
        viewModel.getErrorMessage().observe(this, message -> {
            loadingDialog.dismiss();
            if (message.contains("Expired") || message.contains("Invalid")) {
                // reset keys to null
                AppPreferences.setAuthToken(this, null);
                AppPreferences.setAuthExp(this, null);
                Toast.makeText(this, "Unauthorized: " + message, Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, message, Toast.LENGTH_LONG).show();
            }
        });

    }
}