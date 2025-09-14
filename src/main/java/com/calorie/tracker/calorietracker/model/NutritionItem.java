package com.calorie.tracker.calorietracker.model;

public class NutritionItem {
    private String name;
    private double calories;
    private double serving_size_g;
    private double fat_total_g;
    private double protein_g;
    private double carbohydrates_total_g;

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getCalories() { return calories; }
    public void setCalories(double calories) { this.calories = calories; }

    public double getServing_size_g() { return serving_size_g; }
    public void setServing_size_g(double serving_size_g) { this.serving_size_g = serving_size_g; }

    public double getFat_total_g() { return fat_total_g; }
    public void setFat_total_g(double fat_total_g) { this.fat_total_g = fat_total_g; }

    public double getProtein_g() { return protein_g; }
    public void setProtein_g(double protein_g) { this.protein_g = protein_g; }

    public double getCarbohydrates_total_g() { return carbohydrates_total_g; }
    public void setCarbohydrates_total_g(double carbohydrates_total_g) { this.carbohydrates_total_g = carbohydrates_total_g; }
}

