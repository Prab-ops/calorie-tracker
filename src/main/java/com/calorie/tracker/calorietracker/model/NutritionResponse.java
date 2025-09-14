package com.calorie.tracker.calorietracker.model;

import java.util.List;

public class NutritionResponse {
    private List<NutritionItem> items;

    public List<NutritionItem> getItems() { return items; }
    public void setItems(List<NutritionItem> items) { this.items = items; }
}
