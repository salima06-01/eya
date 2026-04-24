package com.example.sweetdish.models;

public class recipe {
    private int id;
    private String name;
    private String category;
    private String description;
    private String ingredients;
    private String steps;
    private int cookingTime;
    private float estimatedCost;
    private String allergies;
    private float rating;
    private String imageUrl;
    private boolean isFavourite;
    private String temperature;

    // Constructeur complet
    public Recipe(int id, String name, String category, String description,
                  String ingredients, String steps, int cookingTime, float estimatedCost,
                  String allergies, float rating, String imageUrl, boolean isFavourite, String temperature) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.ingredients = ingredients;
        this.steps = steps;
        this.cookingTime = cookingTime;
        this.estimatedCost = estimatedCost;
        this.allergies = allergies;
        this.rating = rating;
        this.imageUrl = imageUrl;
        this.isFavourite = isFavourite;
        this.temperature = temperature;
    }

    // Constructeur simple
    public recipe(int id, String name, String category, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.rating = 0;
        this.isFavourite = false;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getIngredients() { return ingredients; }
    public String getSteps() { return steps; }
    public int getCookingTime() { return cookingTime; }
    public float getEstimatedCost() { return estimatedCost; }
    public String getAllergies() { return allergies; }
    public float getRating() { return rating; }
    public String getImageUrl() { return imageUrl; }
    public boolean isFavourite() { return isFavourite; }
    public String getTemperature() { return temperature; }

    // Setters
    public void setRating(float rating) { this.rating = rating; }
    public void setFavourite(boolean favourite) { this.isFavourite = favourite; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
}

}


