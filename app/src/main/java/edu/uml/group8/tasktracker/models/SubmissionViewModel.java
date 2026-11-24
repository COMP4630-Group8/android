package edu.uml.group8.tasktracker.models;

import android.app.Application;
import android.net.Uri;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.Submission;

public class SubmissionViewModel extends AndroidViewModel {
    private final Client client;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private final MutableLiveData<List<Submission>> submissionFeed = new MutableLiveData<>();
    private final MutableLiveData<List<Submission>> submissions = new MutableLiveData<>();
    private final MutableLiveData<List<Submission>> submission = new MutableLiveData<>();
    private final MutableLiveData<Submission> createdSubmission = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public SubmissionViewModel(@NonNull Application application) {
        super(application);
        this.client = new Client(application.getApplicationContext());
    }

    public LiveData<List<Submission>> getSubmissions() {
        return submissions;
    }

    public LiveData<List<Submission>> getSubmission() {
        return submission;
    }

    public LiveData<Submission> getCreatedSubmission() {
        return createdSubmission;
    }

    public LiveData<List<Submission>> getSubmissionFeed() {
        return submissionFeed;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void loadSubmissions(String leagueID) {
        executor.execute(() -> {
            try {
                List<Submission> result = client.getLeagueSubmissions(leagueID);
                submissions.postValue(result);
            } catch (Exception e) {
                errorMessage.postValue(e.getMessage());
            }
        });
    }

    public void loadSubmissions(String leagueID, String taskID) {
        executor.execute(() -> {
            try {
                List<Submission> result = client.getLeagueSubmissions(leagueID, taskID);
                submissions.postValue(result);
            } catch (Exception e) {
                errorMessage.postValue(e.getMessage());
            }
        });
    }

    public void loadSubmissionFeed() {
        Log.d("loadSubmissionFeed()", "called method");
        executor.execute(() -> {
            try {
                List<Submission> result = client.getSubmissionsFeed();
                Log.d("loadSubmissionFeed()", "got the list returning");
                submissionFeed.postValue(result);
            } catch (Exception e) {
                errorMessage.postValue(e.getMessage());
            }
        });
    }

    public void createSubmission(String leagueID, String taskID, String notes, @Nullable Uri imageUri) {
        executor.execute(() -> {
            try {
                Submission created = client.createSubmission(leagueID, taskID, notes, imageUri);
                createdSubmission.postValue(created);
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
