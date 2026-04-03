class MaggiExecutor {

    public static void main(String[] args) {

        Maggi ref = new Maggi();

        boolean added = ref.addIngredient("Noodles");
        System.out.println(added);

        added = ref.addIngredient("Masala");
        System.out.println(added);

        added = ref.addIngredient("Salt");
        System.out.println(added);

        added = ref.addIngredient("Water");
        System.out.println(added);

        added = ref.addIngredient("Oil");
        System.out.println(added);

        added = ref.addIngredient("Onion");
        System.out.println(added);

        added = ref.addIngredient("Tomato");
        System.out.println(added);

        added = ref.addIngredient("Green Chilli");
        System.out.println(added);

        added = ref.addIngredient("Capsicum");
        System.out.println(added);

        added = ref.addIngredient("Carrot");
        System.out.println(added);

        added = ref.addIngredient("Peas");
        System.out.println(added);

        added = ref.addIngredient("Cheese");
        System.out.println(added);

        ref.getAddIngredients();
    }
}