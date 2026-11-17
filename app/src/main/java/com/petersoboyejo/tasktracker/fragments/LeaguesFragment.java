package com.petersoboyejo.tasktracker.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavDirections;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.petersoboyejo.tasktracker.adapters.LeaguesAdapter;
import com.petersoboyejo.tasktracker.adapters.OnLeaguesListener;
import com.petersoboyejo.tasktracker.api.Client;
import com.petersoboyejo.tasktracker.api.models.League;
import com.petersoboyejo.tasktracker.databinding.FragmentLeaguesBinding;

import org.json.JSONException;

import java.util.List;


public class LeaguesFragment extends Fragment {

    FragmentLeaguesBinding binding;

    public LeaguesFragment() {
    }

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

        TextView leagueCountTV = binding.leagueCountTV;
        RecyclerView recyclerView = binding.rvActiveEvents;
        ExtendedFloatingActionButton createLeagueButton = binding.fabCreateLeague;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        Client api = new Client(getContext()); // API for HTTP requests

        createLeagueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavDirections action =
                        LeaguesFragmentDirections.actionLeaguesFragmentToCreateLeagueFragment();
                Navigation.findNavController(v).navigate(action);
            }
        });

        try {
            List<League> events = api.getEvents();
            LeaguesAdapter adapter = new LeaguesAdapter(events, new OnLeaguesListener() {
                @Override
                public void onViewEventClicked(int position) {
                    if (getView() != null) {
                        String leagueID = events.get(position).getId();
                        NavDirections action =
                                LeaguesFragmentDirections.actionLeaguesFragmentToLeagueDetailsFragment(leagueID);
                        Navigation.findNavController(getView()).navigate(action);
                    }
                }
            });
            recyclerView.setAdapter(adapter);
            leagueCountTV.setText(String.format("%d in progress", events.size()));
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentLeaguesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

}