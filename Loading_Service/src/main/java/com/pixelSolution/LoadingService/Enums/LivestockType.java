package com.pixelSolution.LoadingService.Enums;

public enum LivestockType {
    // POULTRY
    DUCK("Duck", LivestockCategory.POULTRY),
    TURKEY("Turkey", LivestockCategory.POULTRY),
    GOOSE("Goose", LivestockCategory.POULTRY),

    // DOMESTIC
    COW("Cow", LivestockCategory.DOMESTIC),
    BUFFALO("Buffalo", LivestockCategory.DOMESTIC),
    SHEEP("Sheep", LivestockCategory.DOMESTIC),
    GOAT("Goat", LivestockCategory.DOMESTIC),
    PIG("Pig", LivestockCategory.DOMESTIC),
    HORSE("Horse", LivestockCategory.DOMESTIC),

    // REGIONAL
    CAMEL("Camel", LivestockCategory.REGIONAL),
    YAK("Yak", LivestockCategory.REGIONAL),
    DONKEY("Donkey", LivestockCategory.REGIONAL),
    MULE("Mule", LivestockCategory.REGIONAL);

    private final String displayName;
    private final LivestockCategory category;

    LivestockType(String displayName, LivestockCategory category) {
        this.displayName = displayName;
        this.category = category;
    }

    public String getDisplayName() { return displayName; }
    public LivestockCategory getCategory() { return category; }
}