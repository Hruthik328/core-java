class MattressExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = Mattress.getBrand();
        System.out.println("Brand: " + brand);

        String name = Mattress.getProductName();
        System.out.println("Product Name: " + name);

        String color = Mattress.getColor();
        System.out.println("Color: " + color);

        String weight = Mattress.getShippingWeight();
        System.out.println("Shipping Weight: " + weight);

        String model = Mattress.getModelNumber();
        System.out.println("Model Number: " + model);

        String partNumber = Mattress.getPartNumber();
        System.out.println("Item Part Number: " + partNumber);

        String assembly = Mattress.isAssemblyRequired();
        System.out.println("Is Assembly Required: " + assembly);

        String primaryMaterial = Mattress.getPrimaryMaterial();
        System.out.println("Primary Material: " + primaryMaterial);

        String upholstery = Mattress.getUpholsteryMaterial();
        System.out.println("Upholstery Material: " + upholstery);

        String capacity = Mattress.getCapacity();
        System.out.println("Capacity: " + capacity);

        String pieces = Mattress.getNumberOfPieces();
        System.out.println("Number of Pieces: " + pieces);

        String box = Mattress.getBoxContents();
        System.out.println("Box Contents: " + box);

        String shape = Mattress.getItemShape();
        System.out.println("Item Shape: " + shape);

        String topFinish = Mattress.getTopFinish();
        System.out.println("Top Finish: " + topFinish);

        String comfort = Mattress.getMattressComfort();
        System.out.println("Mattress Comfort: " + comfort);

        String assemblyType = Mattress.getAssemblyType();
        System.out.println("Assembly Type: " + assemblyType);

        String manufacturer = Mattress.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String country = Mattress.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        System.out.println("Main Ended");
    }
}