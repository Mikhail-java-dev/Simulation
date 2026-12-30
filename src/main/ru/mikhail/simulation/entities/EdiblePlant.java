package ru.mikhail.simulation.entities;

public abstract class EdiblePlant extends Entity implements Edible, Growable {
    private int nutritionValue;
    private final int maxNutritionValue;

    public EdiblePlant(int nutritionValue, int maxNutritionValue) {
        this.maxNutritionValue = maxNutritionValue;
        this.nutritionValue = nutritionValue;
    }

    @Override
    public void startNextGrowthCycle() {
        if (nutritionValue < maxNutritionValue) {
            nutritionValue++;
        }
    }

    @Override
    public int getNutritionValue() {
        return nutritionValue;
    }
}
