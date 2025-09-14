package com.calorie.tracker.calorietracker.model;

public class NutritionDTO {
    private double calories;
    private double protein;
    private double carbs;
    private double fat;

    public NutritionDTO(double calories, double protein, double carbs, double fat) {
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
    }

    // Getters
    public double getCalories() { return calories; }
    public double getProtein() { return protein; }
    public double getCarbs() { return carbs; }
    public double getFat() { return fat; }
}
