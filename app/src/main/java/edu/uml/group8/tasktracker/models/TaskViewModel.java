package edu.uml.group8.tasktracker.models;

import android.app.Application;
import android.net.Uri;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.Task;

public class TaskViewModel extends AndroidViewModel {
    private final Client client;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private final MutableLiveData<List<Task>> tasks = new MutableLiveData<>();
    private final MutableLiveData<List<Task>> agenda = new MutableLiveData<>();
    private final MutableLiveData<Task> task = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public TaskViewModel(@NonNull Application application) {
        super(application);
        this.client = new Client(application.getApplicationContext());
    }

    public LiveData<List<Task>> getTasks() {
        return tasks;
    }

    public LiveData<List<Task>> getAgenda() {
        return agenda;
    }

    public LiveData<Task> getTask() {
        return task;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void loadTasks(String leagueID) {
        executor.execute(() -> {
            try {
                List<Task> result = client.getTasks(leagueID);
                tasks.postValue(result);
            } catch (Exception e) {
                errorMessage.postValue(e.getMessage());
            }
        });
    }

    public void loadAgenda(String leagueID, String taskID) {
        executor.execute(() -> {
            try {
                List<Task> result = client.getAgenda();
                agenda.postValue(result);
            } catch (Exception e) {
                errorMessage.postValue(e.getMessage());
            }
        });
    }

    public void loadTask(String leagueID, String id) {
        executor.execute(() -> {
            try {
                Task result = client.getTask(leagueID, id);
                task.postValue(result);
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
