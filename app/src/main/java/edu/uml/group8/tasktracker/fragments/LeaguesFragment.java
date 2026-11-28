package edu.uml.group8.tasktracker.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

import edu.uml.group8.tasktracker.R;
import edu.uml.group8.tasktracker.adapters.LeaguesAdapter;
import edu.uml.group8.tasktracker.adapters.OnLeaguesListener;
import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.League;
import edu.uml.group8.tasktracker.databinding.FragmentLeaguesBinding;
import edu.uml.group8.tasktracker.dialogs.LoadingDialog;
import edu.uml.group8.tasktracker.models.LeagueViewModel;
import edu.uml.group8.tasktracker.models.SubmissionViewModel;

import org.json.JSONException;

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


    public LeaguesFragment() {}

    public static LeaguesFragment newInstance(String param1, String param2) {
        LeaguesFragment fragment = new LeaguesFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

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

        createLeagueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavDirections action =
                        LeaguesFragmentDirections.actionLeaguesFragmentToCreateLeagueFragment(R.id.leaguesFragment);
                Navigation.findNavController(v).navigate(action);
            }
        });

        // View Model Setup
        LeagueViewModel viewModel = new ViewModelProvider(this).get(LeagueViewModel.class);
        viewModel.getLeagues().observe(getViewLifecycleOwner(), leagues -> {
            this.leagues = leagues;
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
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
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
        leagueCountTV.setText(String.format("%d in progress", leagues.size()));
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