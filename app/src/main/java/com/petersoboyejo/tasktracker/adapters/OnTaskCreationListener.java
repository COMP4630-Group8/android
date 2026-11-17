package com.petersoboyejo.tasktracker.adapters;

// Custom listeners to interact with parent class (fragment in this class)
public interface OnTaskCreationListener {
    void onTaskTitleChanged(int position, String title);
    void onTaskDescriptionChanged(int position, String description);
    void onTaskPointsIncreased(int position);
    void onTaskPointsDecreased(int position);
    void onTaskImagePermsChanged(int position, boolean imagePerms);
    void onTaskRemoved(int position);
}
