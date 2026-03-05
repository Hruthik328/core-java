public class PhilipsHairDryerExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String productName = PhilipsHairDryer.getProductName();
        System.out.println("Product Name: " + productName);

        String manufacturer = PhilipsHairDryer.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String country = PhilipsHairDryer.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        String modelNumber = PhilipsHairDryer.getItemModelNumber();
        System.out.println("Item Model Number: " + modelNumber);

        String dimensions = PhilipsHairDryer.getProductDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String asin = PhilipsHairDryer.getASIN();
        System.out.println("ASIN: " + asin);

        System.out.println("Main Ended");
    }
}