package edu.uml.group8.tasktracker.models;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.CreateLeagueRequest;
import edu.uml.group8.tasktracker.api.models.League;

public class LeagueViewModel extends AndroidViewModel {
    private final Client client;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private final MutableLiveData<List<League>> leagues = new MutableLiveData<>();
    private final MutableLiveData<League> league = new MutableLiveData<>();
    private final MutableLiveData<League> createdLeague = new MutableLiveData<>();
    private final MutableLiveData<League> joinedLeague = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public LeagueViewModel(@NonNull Application application) {
        super(application);
        this.client = new Client(application.getApplicationContext());
    }

    public LiveData<List<League>> getLeagues() {
        return leagues;
    }

    public LiveData<League> getLeague() {
        return league;
    }

    public LiveData<League> getCreatedLeague() {
        return createdLeague;
    }

    public LiveData<League> getJoinedLeague() {
        return joinedLeague;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void loadLeagues() {
        Log.d("LeagueViewModel", "Loading Leagues...");
        executor.execute(() -> {
            try {
                List<League> result = client.getLeagues();
                leagues.postValue(result);
            } catch (Exception e) {
                errorMessage.postValue(e.getMessage());
            }
        });
    }

    public void loadLeague(String id) {
        executor.execute(() -> {
            try {
                League result = client.getLeague(id);
                league.postValue(result);
            } catch (Exception e) {
                errorMessage.postValue(e.getMessage());
            }
        });
    }

    public void createLeague(CreateLeagueRequest request) {
        executor.execute(() -> {
            try {
                League created = client.createLeague(request);
                createdLeague.postValue(created);
            } catch (Exception e) {
                errorMessage.postValue(e.getMessage());
            }
        });
    }

    public void joinLeague(String code) {
        executor.execute(() -> {
            try {
                League joined = client.joinLeague(code);
                joinedLeague.postValue(joined);
            } catch (Exception e) {
                errorMessage.postValue(e.getMessage());
            }
        });
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        executor.shutdownNow();
    }

}
