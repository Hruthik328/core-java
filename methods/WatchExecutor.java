

class WatchExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = Watch.getBrand();
        System.out.println("Brand: " + brand);

        String name = Watch.getProductName();
        System.out.println("Product Name: " + name);

        String model = Watch.getModelNumber();
        System.out.println("Model Number: " + model);

        String department = Watch.getDepartment();
        System.out.println("Department: " + department);

        String batteries = Watch.getBatteries();
        System.out.println("Batteries: " + batteries);

        String discontinued = Watch.isDiscontinued();
        System.out.println("Is Discontinued: " + discontinued);

        String dimensions = Watch.getDimensions();
        System.out.println("Package Dimensions: " + dimensions);

        String weight = Watch.getWeight();
        System.out.println("Item Weight: " + weight);

        String country = Watch.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        String manufacturer = Watch.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String importer = Watch.getImporter();
        System.out.println("Importer: " + importer);

        String asin = Watch.getASIN();
        System.out.println("ASIN: " + asin);

        String netQty = Watch.getNetQuantity();
        System.out.println("Net Quantity: " + netQty);

        String genericName = Watch.getGenericName();
        System.out.println("Generic Name: " + genericName);

        String date = Watch.getFirstAvailableDate();
        System.out.println("Date First Available: " + date);

        System.out.println("Main Ended");
    }
}