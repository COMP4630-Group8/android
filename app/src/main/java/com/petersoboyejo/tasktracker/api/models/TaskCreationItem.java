package com.petersoboyejo.tasktracker.api.models;

public class TaskCreationItem {
    private String title, description;
    int points;
    boolean acceptsImage;

    public TaskCreationItem() {
        this.title = "";
        this.description = "";
        this.points = 50;
        this.acceptsImage = false;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getPoints() {
        return points;
    }

    public boolean isAcceptsImage() {
        return acceptsImage;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPoints(int points) {
        if (points >= 50) {
            this.points = points;
        }
    }

    public void setAcceptsImage(boolean acceptsImage) {
        this.acceptsImage = acceptsImage;
    }

}
