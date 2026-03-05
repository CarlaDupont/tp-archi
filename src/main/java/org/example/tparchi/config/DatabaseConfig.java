package org.example.tparchi.config;

public class DatabaseConfig {

    private static DatabaseConfig instance;

    private String url;
    private String username;
    private String password;

    private DatabaseConfig() {
        this.url = "jdbc:h2:mem:library";
        this.username = "sa";
        this.password = "";
    }

    public static DatabaseConfig getInstance() {
        if (instance == null) {
            instance = new DatabaseConfig();
        }
        return instance;
    }

    public String getUrl() { return url; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public void setUrl(String url) { this.url = url; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
}