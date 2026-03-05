class ButterflyWetGrinderExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = ButterflyWetGrinder.getBrand();
        System.out.println("Brand: " + brand);

        String name = ButterflyWetGrinder.getProductName();
        System.out.println("Product Name: " + name);

        String power = ButterflyWetGrinder.getPower();
        System.out.println("Power: " + power);

        String body = ButterflyWetGrinder.getBodyMaterial();
        System.out.println("Body Material: " + body);

        String attachments = ButterflyWetGrinder.getAttachments();
        System.out.println("Attachments: " + attachments);

        String drum = ButterflyWetGrinder.getDrumMaterial();
        System.out.println("Drum Material: " + drum);

        String warranty = ButterflyWetGrinder.getWarranty();
        System.out.println("Warranty: " + warranty);

        String color = ButterflyWetGrinder.getColor();
        System.out.println("Color: " + color);

        String style = ButterflyWetGrinder.getStyle();
        System.out.println("Style: " + style);

        String dimensions = ButterflyWetGrinder.getDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String recommended = ButterflyWetGrinder.getRecommendedUses();
        System.out.println("Recommended Uses: " + recommended);

        String specific = ButterflyWetGrinder.getSpecificUses();
        System.out.println("Specific Uses: " + specific);

        String voltage = ButterflyWetGrinder.getVoltage();
        System.out.println("Voltage: " + voltage);

        String year = ButterflyWetGrinder.getManufactureYear();
        System.out.println("Manufacture Year: " + year);

        System.out.println("Main Ended");
    }
}