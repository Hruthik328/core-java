public class LorealShampooExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String productName = LorealShampoo.getProductName();
        System.out.println("Product Name: " + productName);

        String manufacturer = LorealShampoo.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String country = LorealShampoo.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        String modelNumber = LorealShampoo.getItemModelNumber();
        System.out.println("Item Model Number: " + modelNumber);

        String dimensions = LorealShampoo.getProductDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String asin = LorealShampoo.getASIN();
        System.out.println("ASIN: " + asin);

        System.out.println("Main Ended");
    }
}