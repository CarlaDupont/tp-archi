package org.example.tparchi.config;

public enum LibraryConfig {
    INSTANCE;

    private String libraryName = "TpArchi Library";
    private int maxLoanDays = 21;

    public String getLibraryName() { return libraryName; }
    public int getMaxLoanDays() { return maxLoanDays; }

    public void setLibraryName(String libraryName) { this.libraryName = libraryName; }
    public void setMaxLoanDays(int maxLoanDays) { this.maxLoanDays = maxLoanDays; }
}