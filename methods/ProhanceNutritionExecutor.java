public class ProhanceNutritionExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String productName = ProhanceNutrition.getProductName();
        System.out.println("Product Name: " + productName);

        String manufacturer = ProhanceNutrition.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String country = ProhanceNutrition.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        String modelNumber = ProhanceNutrition.getItemModelNumber();
        System.out.println("Item Model Number: " + modelNumber);

        String dimensions = ProhanceNutrition.getProductDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String asin = ProhanceNutrition.getASIN();
        System.out.println("ASIN: " + asin);

        System.out.println("Main Ended");
    }
}