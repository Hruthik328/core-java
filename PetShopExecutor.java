class PetShopExecutor {

    public static void main(String[] args) {

        PetShop ref = new PetShop();

        boolean added = ref.addAccessory("Dog Collar");
        System.out.println(added);

        added = ref.addAccessory("Leash");
        System.out.println(added);

        added = ref.addAccessory("Pet Bed");
        System.out.println(added);

        added = ref.addAccessory("Food Bowl");
        System.out.println(added);

        added = ref.addAccessory("Water Bottle");
        System.out.println(added);

        added = ref.addAccessory("Pet Shampoo");
        System.out.println(added);

        added = ref.addAccessory("Chew Toys");
        System.out.println(added);

        added = ref.addAccessory("Cat Litter");
        System.out.println(added);

        added = ref.addAccessory("Bird Cage");
        System.out.println(added);

        added = ref.addAccessory("Fish Tank");
        System.out.println(added);

        added = ref.addAccessory("Pet Brush");
        System.out.println(added);

        added = ref.addAccessory("Nail Clipper");
        System.out.println(added);

        added = ref.addAccessory("Pet Carrier");
        System.out.println(added);

        added = ref.addAccessory("Training Pads");
        System.out.println(added);

        added = ref.addAccessory("Pet Clothes");
        System.out.println(added);

        added = ref.addAccessory("Aquarium Filter");
        System.out.println(added);

        ref.getAddAccessories();
    }
}