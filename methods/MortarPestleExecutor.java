class MortarPestleExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = MortarPestle.getBrand();
        System.out.println("Brand: " + brand);

        String name = MortarPestle.getProductName();
        System.out.println("Product Name: " + name);

        String material = MortarPestle.getMaterial();
        System.out.println("Material: " + material);

        String color = MortarPestle.getColor();
        System.out.println("Colour: " + color);

        String finish = MortarPestle.getFinishType();
        System.out.println("Finish Type: " + finish);

        String weight = MortarPestle.getItemWeight();
        System.out.println("Item Weight: " + weight);

        String diameter = MortarPestle.getItemDiameter();
        System.out.println("Item Diameter: " + diameter);

        String upc = MortarPestle.getUPC();
        System.out.println("UPC: " + upc);

        String manufacturer = MortarPestle.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String origin = MortarPestle.getCountryOfOrigin();
        System.out.println("Country of Origin: " + origin);

        String model = MortarPestle.getModelNumber();
        System.out.println("Model Number: " + model);

        String memory = MortarPestle.getMemorySticks();
        System.out.println("Number of Memory Sticks: " + memory);

        String components = MortarPestle.getIncludedComponents();
        System.out.println("Included Components: " + components);

        System.out.println("Main Ended");
    }
}