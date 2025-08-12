package com.designpatterns.builder.without;


public class House {

    // Basic attributes of the house
    private String foundation;
    private String structure;
    private String roof;

    // Optional features
    private boolean hasGarage;
    private boolean hasSwimmingPool; // Always initialized to false in the constructor, cannot be customized
    private boolean hasGarden;

    // Constructor to initialize a house object
    public House(String foundation, String structure, String roof, boolean hasGarage, boolean hasGarden) {
        this.foundation = foundation;
        this.structure = structure;
        this.roof = roof;
        this.hasGarage = hasGarage;

        // PROBLEM: `hasSwimmingPool` is hardcoded to `false`, making it impossible to set it through the constructor.
        // This limits flexibility and forces users to accept this default value.
        this.hasSwimmingPool = false;

        this.hasGarden = hasGarden;
    }

    // Generates a string representation of the house object
    @Override
    public String toString() {
        return "House [foundation=" + foundation + ", structure=" + structure + ", roof=" + roof + ", hasGarage="
                + hasGarage + ", hasSwimmingPool=" + hasSwimmingPool + ", hasGarden=" + hasGarden + "]";
    }
}

