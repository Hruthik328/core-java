class GoProHero13Executor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = GoProHero13.getBrand();
        System.out.println("Brand: " + brand);

        String name = GoProHero13.getProductName();
        System.out.println("Product Name: " + name);

        String manufacturer = GoProHero13.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String country = GoProHero13.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        String model = GoProHero13.getModelNumber();
        System.out.println("Item Model Number: " + model);

        String dimensions = GoProHero13.getDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String weight = GoProHero13.getWeight();
        System.out.println("Item Weight: " + weight);

        String asin = GoProHero13.getASIN();
        System.out.println("ASIN: " + asin);

        System.out.println("Main Ended");
    }
}