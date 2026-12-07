package edu.uml.group8.tasktracker;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import edu.uml.group8.tasktracker.databinding.ActivityMainBinding;
import edu.uml.group8.tasktracker.databinding.ActivitySetupBinding;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;

public class SetupActivity extends AppCompatActivity {

    // UI elements
    private LoadingDialog loadingDialog;

    private ActivitySetupBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Setup View Binding
        binding = ActivitySetupBinding.inflate(getLayoutInflater());
        View rootView = binding.getRoot();
        setContentView(rootView);

        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Auth Check
        String savedAuthKey = AppPreferences.getAuthToken(this);
        if (savedAuthKey != null) {
            loadingDialog = new LoadingDialog(this, R.color.brand_primary_emerald);
            loadingDialog.show();
        }

        // TODO: Verify expiration and see if auth can be refreshed

    }
}