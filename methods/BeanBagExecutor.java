class BeanBagExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = BeanBag.getBrand();
        System.out.println("Brand: " + brand);

        String name = BeanBag.getProductName();
        System.out.println("Product Name: " + name);

        String color = BeanBag.getColor();
        System.out.println("Color: " + color);

        String dimensions = BeanBag.getDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String pattern = BeanBag.getPattern();
        System.out.println("Pattern: " + pattern);

        String feature = BeanBag.getSpecialFeature();
        System.out.println("Special Feature: " + feature);

        String material = BeanBag.getMaterial();
        System.out.println("Material: " + material);

        String ageRange = BeanBag.getAgeRange();
        System.out.println("Age Range: " + ageRange);

        String fabricType = BeanBag.getFabricType();
        System.out.println("Fabric Type: " + fabricType);

        String style = BeanBag.getStyle();
        System.out.println("Style: " + style);

        String components = BeanBag.getIncludedComponents();
        System.out.println("Included Components: " + components);

        String uses = BeanBag.getRecommendedUses();
        System.out.println("Recommended Uses: " + uses);

        String firmness = BeanBag.getFirmnessDescription();
        System.out.println("Item Firmness: " + firmness);

        String care = BeanBag.getCareInstructions();
        System.out.println("Product Care Instructions: " + care);

        String size = BeanBag.getSize();
        System.out.println("Size: " + size);

        String shape = BeanBag.getShape();
        System.out.println("Shape: " + shape);

        String usage = BeanBag.getUsage();
        System.out.println("Indoor/Outdoor Usage: " + usage);

        System.out.println("Main Ended");
    }
}