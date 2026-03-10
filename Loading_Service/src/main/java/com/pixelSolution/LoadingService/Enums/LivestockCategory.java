package com.pixelSolution.LoadingService.Enums;

public enum LivestockCategory {
    POULTRY("Poultry (Birds)"),
    DOMESTIC("Farm & Domestic"),
    REGIONAL("Large & Regional Work");

    private final String displayName;

    LivestockCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() { return displayName; }
}