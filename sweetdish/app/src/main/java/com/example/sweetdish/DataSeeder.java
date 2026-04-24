package com.example.sweetdish;

import com.example.sweetdish.models.recipe;
import java.util.ArrayList;
import java.util.List;

public class DataSeeder {

    public static List<recipe> getSampleRecipes() {
        List<recipe> recipes = new ArrayList<>();

        recipes.add(new recipe(1, "Chocolate Brownies", "Chocolate",
                "Rich and fudgy brownies",
                "2 cups flour\n1 cup cocoa\n2 eggs\n1 cup butter\n2 cups sugar",
                "Mix dry ingredients\nAdd wet ingredients\nBake at 180°C for 25 minutes",
                25, 3.5f, "Dairy, Eggs", 4.5f, "brownie.jpg", false, "warm"));

        recipes.add(new recipe(2, "Vanilla Ice Cream", "No-bake",
                "Smooth and creamy",
                "1 cup cream\n1 cup milk\n1 cup sugar\n2 tsp vanilla",
                "Mix ingredients\nChurn for 30 minutes\nFreeze overnight",
                60, 2.0f, "Dairy", 5.0f, "icecream.jpg", false, "cold"));

        recipes.add(new recipe(3, "Strawberry Cheesecake", "Fruity",
                "Classic cheesecake with fresh strawberries",
                "250g biscuits\n300g cream cheese\n1 cup sugar\n2 cups strawberries",
                "Make crust\nMix cheese filling\nBake 45 minutes\nCool and refrigerate",
                45, 5.0f, "Dairy, Gluten", 4.8f, "cheesecake.jpg", false, "cold"));

        recipes.add(new recipe(4, "Chocolate Fondant", "Chocolate",
                "Molten chocolate centre",
                "200g chocolate\n100g butter\n4 eggs\n1/2 cup flour",
                "Melt chocolate\nMix with butter\nAdd eggs\nBake 12 minutes at 190°C",
                12, 4.0f, "Dairy, Eggs", 4.7f, "fondant.jpg", false, "warm"));

        recipes.add(new recipe(5, "Lemon Tart", "Fruity",
                "Zesty and fresh",
                "Pastry dough\n5 lemons\n3 eggs\n150g sugar\n100g butter",
                "Make pastry\nMake lemon curd\nFill tart\nBake 25 minutes",
                25, 3.0f, "Dairy, Gluten", 4.3f, "lemontart.jpg", false, "warm"));

        recipes.add(new recipe(6, "Matcha Ice Cream", "No-bake",
                "Japanese green tea flavour",
                "2 tsp matcha powder\n1 cup cream\n1 cup milk\n100g sugar",
                "Whisk matcha\nMix with cream and milk\nChurn\nFreeze",
                45, 2.5f, "Dairy", 4.6f, "matcha.jpg", false, "cold"));

        recipes.add(new recipe(7, "Tiramisu", "No-bake",
                "Italian dessert with coffee",
                "24 ladyfingers\n600g mascarpone\n4 eggs\n200ml coffee\n50g cocoa",
                "Soak ladyfingers in coffee\nLayer with mascarpone cream\nDust with cocoa\nChill 4 hours",
                240, 4.5f, "Dairy, Eggs, Gluten", 4.9f, "tiramisu.jpg", false, "cold"));

        recipes.add(new recipe(8, "Carrot Cake", "Fruity",
                "Moist cake with cream cheese frosting",
                "3 cups grated carrots\n2 cups flour\n300g sugar\n3 eggs\n1 cup oil",
                "Mix all ingredients\nBake at 180°C for 35 minutes\nTop with frosting",
                35, 3.5f, "Dairy, Gluten, Eggs", 4.4f, "carrotcake.jpg", false, "warm"));

        recipes.add(new recipe(9, "Pistachio Macarons", "No-bake",
                "Delicate French treats",
                "150g almond flour\n150g powdered sugar\n50g pistachio powder\n4 egg whites\n30g sugar",
                "Fold ingredients gently\nPipe onto baking sheet\nBake 15 minutes at 150°C",
                15, 6.0f, "Nuts, Eggs", 4.8f, "macarons.jpg", false, "cold"));

        recipes.add(new recipe(10, "Chocolate Lava Cake", "Chocolate",
                "Ultimate chocolate lover dessert",
                "200g dark chocolate\n100g butter\n3 eggs\n50g sugar\n30g flour",
                "Melt chocolate and butter\nBeat eggs with sugar\nFold in chocolate\nBake 10-12 minutes",
                12, 4.5f, "Dairy, Eggs", 4.9f, "lavacake.jpg", false, "warm"));

        recipes.add(new recipe(11, "Fresh Fruit Salad", "Fruity",
                "Refreshing mix of seasonal fruits",
                "2 apples\n3 bananas\n2 cups berries\n2 oranges\n1 cup honey",
                "Chop all fruits\nMix in bowl\nDrizzle with honey\nChill before serving",
                10, 1.5f, "None", 4.2f, "fruitsalad.jpg", false, "cold"));

        recipes.add(new recipe(12, "Crème Brûlée", "No-bake",
                "Caramelized custard dessert",
                "1 cup cream\n1 cup milk\n5 egg yolks\n100g sugar\n1 tsp vanilla",
                "Heat cream and milk\nBeat yolks with sugar\nMix\nBake in water bath 40 minutes\nCaramelize top",
                40, 4.0f, "Dairy, Eggs", 4.7f, "creme.jpg", false, "warm"));

        recipes.add(new recipe(13, "Mango Sorbet", "Fruity",
                "Light and refreshing mango ice",
                "4 ripe mangos\n1/2 cup sugar\n1/4 cup lemon juice\n1/2 cup water",
                "Blend mangos\nMix with sugar syrup\nChurn\nFreeze",
                30, 2.0f, "None", 4.6f, "sorbet.jpg", false, "cold"));

        recipes.add(new recipe(14, "Honey Cake", "Fruity",
                "Traditional Middle Eastern sweet cake",
                "2 cups flour\n1 cup honey\n3 eggs\n1/2 cup oil\n1 tsp cinnamon",
                "Mix honey and eggs\nAdd flour gradually\nBake at 170°C for 30 minutes",
                30, 2.5f, "Gluten, Eggs", 4.5f, "honeycake.jpg", false, "warm"));

        recipes.add(new recipe(15, "Panna Cotta", "No-bake",
                "Silky Italian cream pudding",
                "500ml cream\n100ml milk\n4 gelatine sheets\n80g sugar\n1 tsp vanilla",
                "Heat cream and milk\nDissolve gelatine\nMix all\nPour into molds\nChill 4 hours",
                240, 3.5f, "Dairy, Gelatine", 4.8f, "pannacotta.jpg", false, "cold"));

        return recipes;
    }
}