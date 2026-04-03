class Maggi {

    String ingredients[] = new String[12];
    int index;

    public boolean addIngredient(String ingredient) {
        boolean isIngredientAdded = false;

        if (index < ingredients.length) {
            if (ingredient != null && !ingredient.isEmpty()) {

                ingredients[index++] = ingredient;
                isIngredientAdded = true;

            } else {
                System.out.println(ingredient + " is not valid");
            }
        } else {
            System.out.println("Ingredients list is full");
        }

        return isIngredientAdded;
    }

    public void getAddIngredients() {
        for (String ingredient : ingredients)
            System.out.println(ingredient);
    }
}