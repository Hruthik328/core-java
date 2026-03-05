class XiaomiPowerBankExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = XiaomiPowerBank.getBrand();
        System.out.println("Brand: " + brand);

        String name = XiaomiPowerBank.getProductName();
        System.out.println("Product Name: " + name);

        String color = XiaomiPowerBank.getColor();
        System.out.println("Color: " + color);

        String dimensions = XiaomiPowerBank.getPackageDimensions();
        System.out.println("Package Dimensions: " + dimensions);

        String weight = XiaomiPowerBank.getWeight();
        System.out.println("Item Weight: " + weight);

        String batteries = XiaomiPowerBank.getBatteries();
        System.out.println("Batteries: " + batteries);

        String model = XiaomiPowerBank.getModelNumber();
        System.out.println("Item Model Number: " + model);

        String features = XiaomiPowerBank.getSpecialFeatures();
        System.out.println("Special Features: " + features);

        String display = XiaomiPowerBank.getOtherDisplayFeatures();
        System.out.println("Other Display Features: " + display);

        String batteryRating = XiaomiPowerBank.getBatteryRating();
        System.out.println("Battery Power Rating: " + batteryRating);

        String box = XiaomiPowerBank.getBoxContents();
        System.out.println("Whats in the Box: " + box);

        String manufacturer = XiaomiPowerBank.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String country = XiaomiPowerBank.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        System.out.println("Main Ended");
    }
}