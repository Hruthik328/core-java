class AmazonExecutor {

    public static void main(String[] args) {

        Amazon ref = new Amazon();

        boolean added = ref.addCategory("Electronics");
        System.out.println(added);

        added = ref.addCategory("Mobiles");
        System.out.println(added);

        added = ref.addCategory("Laptops");
        System.out.println(added);

        added = ref.addCategory("Fashion");
        System.out.println(added);

        added = ref.addCategory("Men Clothing");
        System.out.println(added);

        added = ref.addCategory("Women Clothing");
        System.out.println(added);

        added = ref.addCategory("Home & Kitchen");
        System.out.println(added);

        added = ref.addCategory("Furniture");
        System.out.println(added);

        added = ref.addCategory("Books");
        System.out.println(added);

        added = ref.addCategory("Toys");
        System.out.println(added);

        added = ref.addCategory("Groceries");
        System.out.println(added);

        added = ref.addCategory("Beauty");
        System.out.println(added);

        added = ref.addCategory("Health");
        System.out.println(added);

        added = ref.addCategory("Sports");
        System.out.println(added);

        added = ref.addCategory("Automotive");
        System.out.println(added);

        added = ref.addCategory("Pet Supplies");
        System.out.println(added);

        added = ref.addCategory("Office Products");
        System.out.println(added);

        added = ref.addCategory("Baby Products");
        System.out.println(added);

        added = ref.addCategory("Jewellery");
        System.out.println(added);

        added = ref.addCategory("Music");
        System.out.println(added);

        added = ref.addCategory("Video Games");
        System.out.println(added);

        ref.getAddCategories();
    }
}