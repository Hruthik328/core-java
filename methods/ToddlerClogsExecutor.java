class ToddlerClogsExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = ToddlerClogs.getBrand();
        System.out.println("Brand: " + brand);

        String name = ToddlerClogs.getProductName();
        System.out.println("Product Name: " + name);

        String department = ToddlerClogs.getDepartment();
        System.out.println("Department: " + department);

        String manufacturer = ToddlerClogs.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String packer = ToddlerClogs.getPacker();
        System.out.println("Packer: " + packer);

        String country = ToddlerClogs.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        String asin = ToddlerClogs.getASIN();
        System.out.println("ASIN: " + asin);

        String model = ToddlerClogs.getModelNumber();
        System.out.println("Model Number: " + model);

        String dimensions = ToddlerClogs.getDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String weight = ToddlerClogs.getWeight();
        System.out.println("Item Weight: " + weight);

        String date = ToddlerClogs.getFirstAvailableDate();
        System.out.println("Date First Available: " + date);

        String netQty = ToddlerClogs.getNetQuantity();
        System.out.println("Net Quantity: " + netQty);

        String genericName = ToddlerClogs.getGenericName();
        System.out.println("Generic Name: " + genericName);

        System.out.println("Main Ended");
    }
}