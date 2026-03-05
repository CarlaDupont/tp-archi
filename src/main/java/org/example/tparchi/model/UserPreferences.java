package org.example.tparchi.model;

import java.util.ArrayList;
import java.util.List;

public class UserPreferences implements Cloneable {

    private String theme;
    private boolean notificationsEnabled;
    private List<String> favoriteCategories;

    public UserPreferences(String theme, boolean notificationsEnabled, List<String> favoriteCategories) {
        this.theme = theme;
        this.notificationsEnabled = notificationsEnabled;
        this.favoriteCategories = new ArrayList<>(favoriteCategories);
    }

    public String getTheme() { return theme; }
    public boolean isNotificationsEnabled() { return notificationsEnabled; }
    public List<String> getFavoriteCategories() { return favoriteCategories; }

    public void setTheme(String theme) { this.theme = theme; }
    public void setNotificationsEnabled(boolean notificationsEnabled) { this.notificationsEnabled = notificationsEnabled; }
    public void addCategory(String category) { this.favoriteCategories.add(category); }

    @Override
    public UserPreferences clone() {
        try {
            UserPreferences copy = (UserPreferences) super.clone();
            copy.favoriteCategories = new ArrayList<>(this.favoriteCategories);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString() {
        return "UserPreferences{" +
                "theme='" + theme + '\'' +
                ", notificationsEnabled=" + notificationsEnabled +
                ", favoriteCategories=" + favoriteCategories +
                '}';
    }
}