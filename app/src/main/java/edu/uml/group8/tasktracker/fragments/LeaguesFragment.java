package edu.uml.group8.tasktracker.fragments;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

import org.json.JSONException;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.adapters.LeaguesAdapter;
import edu.uml.group8.tasktracker.adapters.OnLeaguesListener;
import edu.uml.group8.tasktracker.api.Utils;
import edu.uml.group8.tasktracker.api.models.CreateLeagueRequest;
import edu.uml.group8.tasktracker.api.models.League;
import edu.uml.group8.tasktracker.databinding.FragmentLeaguesBinding;
import edu.uml.group8.tasktracker.dialogs.JoinLeagueDialog;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.models.LeagueViewModel;

import java.util.List;


public class LeaguesFragment extends Fragment {

    // UI elements
    private TextView leagueCountTV;
    private RecyclerView recyclerView;
    private ExtendedFloatingActionButton createLeagueButton;
    private LoadingDialog loadingDialog;
    private LinearLayout emptyLeaguesFragmentLL;
    private RelativeLayout activeLeaguesHeader;

    private FragmentLeaguesBinding binding;
    private List<League> leagues;

    private Context context;


    public LeaguesFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        // Get context
        if (getContext() != null)
            context = getContext();

        // View Model Init
        LeagueViewModel viewModel = new ViewModelProvider(this).get(LeagueViewModel.class);

        // Loading Dialog
        loadingDialog = new LoadingDialog(getContext(), R.color.brand_primary_emerald);
        loadingDialog.show();

        // Bindings and RV setup
        activeLeaguesHeader = binding.activeLeaguesHeader;
        emptyLeaguesFragmentLL = binding.emptyLeaguesFragmentLL;
        leagueCountTV = binding.leagueCountTV;
        recyclerView = binding.rvActiveEvents;
        createLeagueButton = binding.fabCreateLeague;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Button Listeners
        createLeagueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavDirections action =
                        LeaguesFragmentDirections.actionLeaguesFragmentToCreateLeagueFragment(R.id.leaguesFragment);
                Navigation.findNavController(v).navigate(action);
            }
        });

        // Toolbar Config
        MenuHost menuHost = requireActivity();
        menuHost.addMenuProvider(new MenuProvider() {
            @Override
            public void onCreateMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
                menuInflater.inflate(R.menu.menu_leagues, menu);
            }
            @Override
            public boolean onMenuItemSelected(@NonNull MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.action_join_league) {
                    JoinLeagueDialog dialog = new JoinLeagueDialog();
                    dialog.setOnJoinLeagueDialogListener(code -> {
                        loadingDialog.show();
                        viewModel.joinLeague(code);
                    });
                    dialog.show(getChildFragmentManager(), "JoinLeagueDialog");
                    return true;
                }
                return false;
            }
        }, getViewLifecycleOwner(), Lifecycle.State.RESUMED);

        // View Model Setup
        viewModel.getLeagues().observe(getViewLifecycleOwner(), leagues -> {
            Log.d("LeaguesFragment", String.format("Go %d leagues", leagues.size()));
            this.leagues = leagues;
            loadingDialog.dismiss();
            updateUI();
        });

        viewModel.getJoinedLeague().observe(getViewLifecycleOwner(), leagues -> {
            viewModel.loadLeagues();
            loadingDialog.dismiss();
            updateUI();
        });

        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            loadingDialog.dismiss();
            if (message != null) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });

        viewModel.loadLeagues();

    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentLeaguesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    private void updateUI() {
        LeaguesAdapter adapter = new LeaguesAdapter(leagues, new OnLeaguesListener() {
            @Override
            public void onViewEventClicked(int position) {
                if (getView() != null) {
                    String leagueID = leagues.get(position).getId();
                    NavDirections action =
                            LeaguesFragmentDirections.actionLeaguesFragmentToLeagueDetailsFragment(leagueID, R.id.leaguesFragment);
                    Navigation.findNavController(getView()).navigate(action);
                }
            }
        });
        recyclerView.setAdapter(adapter);
        leagueCountTV.setText(context.getString(R.string.leagues_in_progress, leagues.size()));
        // Handle empty RV
        if (leagues.isEmpty()) {
            emptyLeaguesFragmentLL.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
            activeLeaguesHeader.setVisibility(View.GONE);
        } else {
            emptyLeaguesFragmentLL.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            activeLeaguesHeader.setVisibility(View.VISIBLE);
        }
    }

}