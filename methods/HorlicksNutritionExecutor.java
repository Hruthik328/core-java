public class HorlicksNutritionExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String productName = HorlicksNutrition.getProductName();
        System.out.println("Product Name: " + productName);

        String productDimensions = HorlicksNutrition.getProductDimensions();
        System.out.println("Product Dimensions: " + productDimensions);

        String manufacturer = HorlicksNutrition.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String asin = HorlicksNutrition.getASIN();
        System.out.println("ASIN: " + asin);

        String itemModelNumber = HorlicksNutrition.getItemModelNumber();
        System.out.println("Item Model Number: " + itemModelNumber);

        String country = HorlicksNutrition.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        String packer = HorlicksNutrition.getPacker();
        System.out.println("Packer: " + packer);

        String itemWeight = HorlicksNutrition.getItemWeight();
        System.out.println("Item Weight: " + itemWeight);

        String itemDimensionsLxWxH = HorlicksNutrition.getItemDimensionsLxWxH();
        System.out.println("Item Dimensions LxWxH: " + itemDimensionsLxWxH);

        String netQuantity = HorlicksNutrition.getNetQuantity();
        System.out.println("Net Quantity: " + netQuantity);

        String includedComponents = HorlicksNutrition.getIncludedComponents();
        System.out.println("Included Components: " + includedComponents);

        String genericName = HorlicksNutrition.getGenericName();
        System.out.println("Generic Name: " + genericName);

        System.out.println("Main Ended");
    }
}