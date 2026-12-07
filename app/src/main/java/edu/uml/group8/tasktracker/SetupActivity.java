package edu.uml.group8.tasktracker;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.uml.group8.tasktracker.api.models.Submission;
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
        } else {
            // TODO: Verify expiration and see if auth can be refreshed
            ExecutorService executor = Executors.newSingleThreadExecutor();
            executor.execute(() -> {
                try {
                    List<Submission> result = client.getTaskSubmissions(leagueID, taskID);
                } catch (Exception e) {
                    Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        }

    }
}