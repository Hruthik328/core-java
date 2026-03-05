class CricketKitBagExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = CricketKitBag.getBrand();
        System.out.println("Brand: " + brand);

        String name = CricketKitBag.getProductName();
        System.out.println("Product Name: " + name);

        String style = CricketKitBag.getStyle();
        System.out.println("Style: " + style);

        String closure = CricketKitBag.getClosureType();
        System.out.println("Closure Type: " + closure);

        String strap = CricketKitBag.getStrapType();
        System.out.println("Strap Type: " + strap);

        String pockets = CricketKitBag.getPocketDescription();
        System.out.println("Pocket Description: " + pockets);

        String capacity = CricketKitBag.getCapacity();
        System.out.println("Capacity: " + capacity);

        String dimensions = CricketKitBag.getDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String shell = CricketKitBag.getShellType();
        System.out.println("Shell Type: " + shell);

        String department = CricketKitBag.getDepartment();
        System.out.println("Department: " + department);

        String manufacturer = CricketKitBag.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String country = CricketKitBag.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        String model = CricketKitBag.getModelNumber();
        System.out.println("Model Number: " + model);

        String asin = CricketKitBag.getASIN();
        System.out.println("ASIN: " + asin);

        System.out.println("Main Ended");
    }
}