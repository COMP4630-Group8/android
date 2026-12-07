package edu.uml.group8.tasktracker.models;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import edu.uml.group8.tasktracker.api.Client;
import edu.uml.group8.tasktracker.api.models.UserSummary;

public class UserViewModel extends AndroidViewModel {
    private final Client client;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private final MutableLiveData<String> key = new MutableLiveData<>();
    private final MutableLiveData<Boolean> loginStatus = new MutableLiveData<>();
    private final MutableLiveData<UserSummary> userSummary = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public UserViewModel(@NonNull Application application) {
        super(application);
        this.client = new Client(application.getApplicationContext());
    }

    public LiveData<String> getKey() {
        return key;
    }

    public LiveData<Boolean> getLoginStatus() {
        return loginStatus;
    }

    public LiveData<UserSummary> getUserSummary() {
        return userSummary;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    public void submitRegistration(String displayName, String fullName) {
        executor.execute(() -> {
            try {
                String result = client.register(displayName, fullName);
                key.postValue(result);
            } catch (Exception e) {
                errorMessage.postValue(e.getMessage());
            }
        });
    }

    public void submitLogin(String displayName, String secretKey) {
        executor.execute(() -> {
            try {
                client.login(displayName, secretKey);
                loginStatus.postValue(true);
            } catch (Exception e) {
                errorMessage.postValue(e.getMessage());
            }
        });
    }

    public void loadUserSummary() {
        executor.execute(() -> {
            try {
                UserSummary result = client.getUserSummary();
                userSummary.postValue(result);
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
