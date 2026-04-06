package com.gamingportal.model;

public enum Category {
    NEWS("Vijesti"),
    REVIEWS("Recenzije"),
    ESPORTS("Esports"),
    GUIDES("Vodiči");

    private final String displayName;

    Category(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}