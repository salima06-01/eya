package com.example.sweetdish;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.sweetdish.models.recipe;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Noms des tables
    private static final String DATABASE_NAME = "sweetdish.db";
    private static final int DATABASE_VERSION = 1;

    // Table USERS
    private static final String TABLE_USERS = "users";
    private static final String COL_USER_ID = "id";
    private static final String COL_USER_NAME = "name";
    private static final String COL_USER_EMAIL = "email";
    private static final String COL_USER_PASSWORD = "password";

    // Table RECIPES
    private static final String TABLE_RECIPES = "recipes";
    private static final String COL_RECIPE_ID = "id";
    private static final String COL_RECIPE_NAME = "name";
    private static final String COL_RECIPE_CATEGORY = "category";
    private static final String COL_RECIPE_DESCRIPTION = "description";
    private static final String COL_RECIPE_INGREDIENTS = "ingredients";
    private static final String COL_RECIPE_STEPS = "steps";
    private static final String COL_RECIPE_COOKING_TIME = "cooking_time";
    private static final String COL_RECIPE_COST = "estimated_cost";
    private static final String COL_RECIPE_ALLERGIES = "allergies";
    private static final String COL_RECIPE_IMAGE = "image_url";
    private static final String COL_RECIPE_TEMPERATURE = "temperature";

    // Table FAVOURITES
    private static final String TABLE_FAVOURITES = "favourites";
    private static final String COL_FAV_USER_ID = "user_id";
    private static final String COL_FAV_RECIPE_ID = "recipe_id";

    // Table RATINGS
    private static final String TABLE_RATINGS = "ratings";
    private static final String COL_RATING_USER_ID = "user_id";
    private static final String COL_RATING_RECIPE_ID = "recipe_id";
    private static final String COL_RATING_VALUE = "rating_value";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Créer table USERS
        String createUsersTable = "CREATE TABLE " + TABLE_USERS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USER_NAME + " TEXT NOT NULL, " +
                COL_USER_EMAIL + " TEXT NOT NULL UNIQUE, " +
                COL_USER_PASSWORD + " TEXT NOT NULL)";
        db.execSQL(createUsersTable);

        // Créer table RECIPES
        String createRecipesTable = "CREATE TABLE " + TABLE_RECIPES + " (" +
                COL_RECIPE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_RECIPE_NAME + " TEXT NOT NULL, " +
                COL_RECIPE_CATEGORY + " TEXT, " +
                COL_RECIPE_DESCRIPTION + " TEXT, " +
                COL_RECIPE_INGREDIENTS + " TEXT, " +
                COL_RECIPE_STEPS + " TEXT, " +
                COL_RECIPE_COOKING_TIME + " INTEGER, " +
                COL_RECIPE_COST + " REAL, " +
                COL_RECIPE_ALLERGIES + " TEXT, " +
                COL_RECIPE_IMAGE + " TEXT, " +
                COL_RECIPE_TEMPERATURE + " TEXT)";
        db.execSQL(createRecipesTable);

        // Créer table FAVOURITES
        String createFavouritesTable = "CREATE TABLE " + TABLE_FAVOURITES + " (" +
                COL_FAV_USER_ID + " INTEGER, " +
                COL_FAV_RECIPE_ID + " INTEGER, " +
                "PRIMARY KEY (" + COL_FAV_USER_ID + ", " + COL_FAV_RECIPE_ID + "))";
        db.execSQL(createFavouritesTable);

        // Créer table RATINGS
        String createRatingsTable = "CREATE TABLE " + TABLE_RATINGS + " (" +
                COL_RATING_USER_ID + " INTEGER, " +
                COL_RATING_RECIPE_ID + " INTEGER, " +
                COL_RATING_VALUE + " REAL, " +
                "PRIMARY KEY (" + COL_RATING_USER_ID + ", " + COL_RATING_RECIPE_ID + "))";
        db.execSQL(createRatingsTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECIPES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FAVOURITES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RATINGS);
        onCreate(db);
    }

    // ===== USERS METHODS =====

    public boolean insertUser(String name, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USER_NAME, name);
        values.put(COL_USER_EMAIL, email);
        values.put(COL_USER_PASSWORD, password);

        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }

    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null,
                COL_USER_EMAIL + "=? AND " + COL_USER_PASSWORD + "=?",
                new String[]{email, password}, null, null, null);

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public boolean emailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, COL_USER_EMAIL + "=?",
                new String[]{email}, null, null, null);

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public String getUserName(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COL_USER_NAME},
                COL_USER_EMAIL + "=?", new String[]{email}, null, null, null);

        if (cursor.moveToFirst()) {
            String name = cursor.getString(0);
            cursor.close();
            return name;
        }
        cursor.close();
        return null;
    }

    // ===== RECIPES METHODS =====

    public boolean insertRecipe(recipe recipe) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_RECIPE_NAME, recipe.getName());
        values.put(COL_RECIPE_CATEGORY, recipe.getCategory());
        values.put(COL_RECIPE_DESCRIPTION, recipe.getDescription());
        values.put(COL_RECIPE_INGREDIENTS, recipe.getIngredients());
        values.put(COL_RECIPE_STEPS, recipe.getSteps());
        values.put(COL_RECIPE_COOKING_TIME, recipe.getCookingTime());
        values.put(COL_RECIPE_COST, recipe.getEstimatedCost());
        values.put(COL_RECIPE_ALLERGIES, recipe.getAllergies());
        values.put(COL_RECIPE_IMAGE, recipe.getImageUrl());
        values.put(COL_RECIPE_TEMPERATURE, recipe.getTemperature());

        long result = db.insert(TABLE_RECIPES, null, values);
        return result != -1;
    }

    public List<recipe> getAllRecipes() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_RECIPES, null, null, null, null, null, null);

        List<recipe> recipes = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                recipe recipe = new recipe(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3)
                );
                recipes.add(recipe);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return recipes;
    }

    public recipe getRecipeById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_RECIPES, null, COL_RECIPE_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null);

        recipe recipe = null;
        if (cursor.moveToFirst()) {
            recipe = new recipe(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    cursor.getInt(6),
                    cursor.getFloat(7),
                    cursor.getString(8),
                    0,
                    cursor.getString(9),
                    false,
                    cursor.getString(10)
            );
        }
        cursor.close();
        return recipe;
    }

    public List<recipe> searchRecipes(String searchTerm) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_RECIPES, null,
                COL_RECIPE_NAME + " LIKE ?",
                new String[]{"%" + searchTerm + "%"}, null, null, null);

        List<recipe> recipes = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                recipe recipe = new recipe(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3)
                );
                recipes.add(recipe);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return recipes;
    }

    // ===== FAVOURITES METHODS =====

    public void addFavourite(int userId, int recipeId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_FAV_USER_ID, userId);
        values.put(COL_FAV_RECIPE_ID, recipeId);
        db.insert(TABLE_FAVOURITES, null, values);
    }

    public void removeFavourite(int userId, int recipeId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_FAVOURITES,
                COL_FAV_USER_ID + "=? AND " + COL_FAV_RECIPE_ID + "=?",
                new String[]{String.valueOf(userId), String.valueOf(recipeId)});
    }

    public List<recipe> getFavourites(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_RECIPES + " INNER JOIN " + TABLE_FAVOURITES + " ON " +
                        TABLE_RECIPES + "." + COL_RECIPE_ID + " = " + TABLE_FAVOURITES + "." + COL_FAV_RECIPE_ID,
                new String[]{TABLE_RECIPES + "." + COL_RECIPE_ID, COL_RECIPE_NAME, COL_RECIPE_CATEGORY, COL_RECIPE_DESCRIPTION},
                COL_FAV_USER_ID + "=?",
                new String[]{String.valueOf(userId)},
                null, null, null
        );

        List<recipe> recipes = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                recipe recipe = new recipe(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3)
                );
                recipes.add(recipe);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return recipes;
    }

    // ===== RATINGS METHODS =====

    public void saveRating(int userId, int recipeId, float ratingValue) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_RATING_USER_ID, userId);
        values.put(COL_RATING_RECIPE_ID, recipeId);
        values.put(COL_RATING_VALUE, ratingValue);

        db.insertWithOnConflict(TABLE_RATINGS, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public float getRating(int userId, int recipeId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_RATINGS, new String[]{COL_RATING_VALUE},
                COL_RATING_USER_ID + "=? AND " + COL_RATING_RECIPE_ID + "=?",
                new String[]{String.valueOf(userId), String.valueOf(recipeId)},
                null, null, null);

        float rating = 0;
        if (cursor.moveToFirst()) {
            rating = cursor.getFloat(0);
        }
        cursor.close();
        return rating;
    }
}