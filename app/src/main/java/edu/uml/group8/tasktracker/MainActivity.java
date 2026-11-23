
package edu.uml.group8.tasktracker;

import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import edu.uml.group8.tasktracker.databinding.ActivityMainBinding;

import java.util.HashSet;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private MaterialToolbar toolbar;
    private ActivityMainBinding binding;

    private BottomNavigationView bottomNav;
    private NavController navController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowInsetsControllerCompat windowInsetsController =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        windowInsetsController.setAppearanceLightStatusBars(true);

        // Setup View Binding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View rootView = binding.getRoot();
        setContentView(rootView);

        // Setup Toolbar
        toolbar = binding.toolbar;
        setSupportActionBar(toolbar);

        ViewCompat.setOnApplyWindowInsetsListener(toolbar, (v, windowInsets) -> {
            Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
            ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
            params.topMargin = insets.top;
            v.setLayoutParams(params);
            return WindowInsetsCompat.CONSUMED;
        });

        // Setup Navigation
        rootView.post(() -> {

            bottomNav = binding.bottomNavigation;
            NavHostFragment navHostFragment =
                    (NavHostFragment) getSupportFragmentManager()
                            .findFragmentById(R.id.nav_host_fragment);

            if (navHostFragment == null) return;

            navController = navHostFragment.getNavController();

            // Top-level destinations
            Set<Integer> topLevelDestinations = new HashSet<>();
            topLevelDestinations.add(R.id.feedFragment);
            topLevelDestinations.add(R.id.leaguesFragment);
            topLevelDestinations.add(R.id.agendaFragment);
            topLevelDestinations.add(R.id.settingsFragment);

            // Toolbar configuration
            AppBarConfiguration appBarConfiguration =
                    new AppBarConfiguration.Builder(topLevelDestinations)
                            .build();

            NavigationUI.setupWithNavController(toolbar, navController, appBarConfiguration);

            // Bottom navigation selection handler
            bottomNav.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (navController.getCurrentDestination() != null &&
                        navController.getCurrentDestination().getId() == itemId) {
                    return true;
                }
                return NavigationUI.onNavDestinationSelected(item, navController);
            });

            // Listen for destination changes
//            navController.addOnDestinationChangedListener(
//                    (controller, destination, arguments) -> {
//                int destinationId = destination.getId();
//                Log.d("MainActivityLog", String.format("destinationId=%s", getResources().getResourceEntryName(destinationId)));
//                int selectedTab = getSelectedTab(controller, destinationId);
//                if (selectedTab != -1) {
//                    MenuItem selectedItem = bottomNav.getMenu().findItem(selectedTab);
//                    if (selectedItem != null && !selectedItem.isChecked()) {
//                        selectedItem.setChecked(true);
//                    }
//                }
//            });
            navController.addOnDestinationChangedListener(
                    (controller, destination, arguments) -> {
                int destinationId = destination.getId();
                int selectedTab;
                // Top Level Fragments
                if (topLevelDestinations.contains(destinationId)) {
                    selectedTab = destinationId;
                } else {
                    // use originTab argument to trace back
                    selectedTab = - 1;
                    if (arguments != null) {
                        selectedTab = arguments.getInt("originTab", -1);
                    }
                }
                // Handle selection
                if (selectedTab != -1) {
                    MenuItem selectedItem = bottomNav.getMenu().findItem(selectedTab);
                    if (selectedItem != null && !selectedItem.isChecked()) {
                        selectedItem.setChecked(true);
                    }
                }
            });

        });
    }

    private int getSelectedTab(NavController controller, int destinationId) {

        // Feed
        if (destinationId == R.id.feedFragment) {
            return R.id.feedFragment;
        }

        // Leagues
        if (destinationId == R.id.leaguesFragment ||
                destinationId == R.id.createLeagueFragment ||
                destinationId == R.id.leagueDetailsFragment ||
                destinationId == R.id.tasksFragment ||
                destinationId == R.id.leagueParticipantsFragment) {
            return R.id.leaguesFragment;
        }

        // Agenda
        if (destinationId == R.id.agendaFragment) {
            return R.id.agendaFragment;
        }

        // Settings
        if (destinationId == R.id.settingsFragment) {
            return R.id.settingsFragment;
        }

        // Task details
        if (destinationId == R.id.taskFragment) {
            NavBackStackEntry previousEntry = controller.getPreviousBackStackEntry();
            if (previousEntry != null) {
                int previousDestination = previousEntry.getDestination().getId();
                if (previousDestination == R.id.leagueDetailsFragment || previousDestination == R.id.tasksFragment) {
                    return R.id.leaguesFragment;
                }
                if (previousDestination == R.id.feedFragment) {
                    return R.id.feedFragment;
                }
            }
            return bottomNav.getSelectedItemId();
        }

        // Submit Fragment
        if (destinationId == R.id.submitFragment) {
            NavBackStackEntry previousEntry = controller.getPreviousBackStackEntry();
            if (previousEntry != null) {
                int previousDestination = previousEntry.getDestination().getId();
                if (previousDestination == R.id.tasksFragment) {
                    return R.id.leaguesFragment;
                }
                if (previousDestination == R.id.taskFragment) {
                    // can either go back to leaguesFragment or feedFragment, hard to tell how to do this
                }
                if (previousDestination == R.id.agendaFragment) {
                    return R.id.agendaFragment;
                }
            }
            return bottomNav.getSelectedItemId();
        }

        return -1;
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        NavController controller = Navigation.findNavController(this, R.id.nav_host_fragment);
        return NavigationUI.onNavDestinationSelected(item, controller) || super.onOptionsItemSelected(item);
    }
}
