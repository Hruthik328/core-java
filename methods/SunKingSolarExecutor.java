class SunKingSolarExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = SunKingSolar.getBrand();
        System.out.println("Brand: " + brand);

        String name = SunKingSolar.getProductName();
        System.out.println("Product Name: " + name);

        String material = SunKingSolar.getMaterial();
        System.out.println("Material: " + material);

        String weight = SunKingSolar.getItemWeight();
        System.out.println("Item Weight: " + weight);

        String efficiency = SunKingSolar.getEfficiency();
        System.out.println("Efficiency: " + efficiency);

        String maxPower = SunKingSolar.getMaxPower();
        System.out.println("Maximum Power: " + maxPower);

        String upc = SunKingSolar.getUPC();
        System.out.println("UPC: " + upc);

        String manufacturer = SunKingSolar.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String model = SunKingSolar.getModelNumber();
        System.out.println("Item Model Number: " + model);

        String dimensions = SunKingSolar.getDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String asin = SunKingSolar.getASIN();
        System.out.println("ASIN: " + asin);

        System.out.println("Main Ended");
    }
}