package edu.uml.group8.tasktracker.models;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.Participant;

public class ParticipantViewModel extends AndroidViewModel {
    private final Client client;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private final MutableLiveData<List<Participant>> participants = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public ParticipantViewModel(@NonNull Application application) {
        super(application);
        this.client = new Client(application.getApplicationContext());
    }

    public LiveData<List<Participant>> getParticipants() {
        return participants;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void loadParticipant(String leagueID) {
        executor.execute(() -> {
            try {
                List<Participant> result = client.getParticipants(leagueID);
                participants.postValue(result);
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
