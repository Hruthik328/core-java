class CargoPantsExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = CargoPants.getBrand();
        System.out.println("Brand: " + brand);

        String name = CargoPants.getProductName();
        System.out.println("Product Name: " + name);

        String material = CargoPants.getMaterial();
        System.out.println("Material: " + material);

        String fit = CargoPants.getFitType();
        System.out.println("Fit Type: " + fit);

        String waist = CargoPants.getWaistType();
        System.out.println("Waist Type: " + waist);

        String design = CargoPants.getDesign();
        System.out.println("Design: " + design);

        String department = CargoPants.getDepartment();
        System.out.println("Department: " + department);

        String manufacturer = CargoPants.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String country = CargoPants.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        String asin = CargoPants.getASIN();
        System.out.println("ASIN: " + asin);

        String partNumber = CargoPants.getItemPartNumber();
        System.out.println("Item Part Number: " + partNumber);

        String dimensions = CargoPants.getDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String weight = CargoPants.getWeight();
        System.out.println("Weight: " + weight);

        System.out.println("Main Ended");
    }
}