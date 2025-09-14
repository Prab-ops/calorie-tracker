package com.calorie.tracker.calorietracker.controller;

import com.calorie.tracker.calorietracker.model.NutritionDTO;
import com.calorie.tracker.calorietracker.model.NutritionItem;
import com.calorie.tracker.calorietracker.model.NutritionResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin; // <- add this
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@CrossOrigin(origins = "*") // <- now it will work
public class CalorieController {

    private static final String API_URL = "https://api.calorieninjas.com/v1/nutrition?query=";
    private static final String API_KEY = "Gr2rR4fYBjVAQgjlBDyqsQ==VFjaPASt4vLw5RDv";

    @GetMapping("/calories")
    public NutritionDTO getCalories(@RequestParam String food) {
        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Api-Key", API_KEY);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<NutritionResponse> response = restTemplate.exchange(
                API_URL + food,
                HttpMethod.GET,
                entity,
                NutritionResponse.class
        );

        NutritionResponse nutritionResponse = response.getBody();

        if (nutritionResponse != null && !nutritionResponse.getItems().isEmpty()) {
            NutritionItem item = nutritionResponse.getItems().get(0);
            return new NutritionDTO(
                    item.getCalories(),
                    item.getProtein_g(),
                    item.getCarbohydrates_total_g(),
                    item.getFat_total_g()
            );
        } else {
            return new NutritionDTO(0, 0, 0, 0);
        }
    }
}
