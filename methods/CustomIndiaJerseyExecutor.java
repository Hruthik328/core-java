public class CustomIndiaJerseyExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String productName = CustomIndiaJersey.getProductName();
        System.out.println("Product Name: " + productName);

        String dateAvailable = CustomIndiaJersey.getDateFirstAvailable();
        System.out.println("Date First Available: " + dateAvailable);

        String manufacturer = CustomIndiaJersey.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String asin = CustomIndiaJersey.getASIN();
        System.out.println("ASIN: " + asin);

        String partNumber = CustomIndiaJersey.getItemPartNumber();
        System.out.println("Item Part Number: " + partNumber);

        String country = CustomIndiaJersey.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        String department = CustomIndiaJersey.getDepartment();
        System.out.println("Department: " + department);

        String packer = CustomIndiaJersey.getPacker();
        System.out.println("Packer: " + packer);

        String netQuantity = CustomIndiaJersey.getNetQuantity();
        System.out.println("Net Quantity: " + netQuantity);

        System.out.println("Main Ended");
    }
}