class KurtaExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = Kurta.getBrand();
        System.out.println("Brand: " + brand);

        String name = Kurta.getProductName();
        System.out.println("Product Name: " + name);

        String material = Kurta.getMaterial();
        System.out.println("Material: " + material);

        String fit = Kurta.getFitType();
        System.out.println("Fit Type: " + fit);

        String sleeve = Kurta.getSleeveType();
        System.out.println("Sleeve Type: " + sleeve);

        String usage = Kurta.getUsage();
        System.out.println("Usage: " + usage);

        String department = Kurta.getDepartment();
        System.out.println("Department: " + department);

        String manufacturer = Kurta.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String packer = Kurta.getPacker();
        System.out.println("Packer: " + packer);

        String importer = Kurta.getImporter();
        System.out.println("Importer: " + importer);

        String country = Kurta.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        String asin = Kurta.getASIN();
        System.out.println("ASIN: " + asin);

        String model = Kurta.getModelNumber();
        System.out.println("Model Number: " + model);

        String dimensions = Kurta.getDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String weight = Kurta.getWeight();
        System.out.println("Item Weight: " + weight);

        System.out.println("Main Ended");
    }
}