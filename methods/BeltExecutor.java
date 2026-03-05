class BeltExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = Belt.getBrand();
        System.out.println("Brand: " + brand);

        String name = Belt.getProductName();
        System.out.println("Product Name: " + name);

        String department = Belt.getDepartment();
        System.out.println("Department: " + department);

        String manufacturer = Belt.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String packer = Belt.getPacker();
        System.out.println("Packer: " + packer);

        String country = Belt.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        String asin = Belt.getASIN();
        System.out.println("ASIN: " + asin);

        String model = Belt.getModelNumber();
        System.out.println("Model Number: " + model);

        String date = Belt.getFirstAvailableDate();
        System.out.println("Date First Available: " + date);

        System.out.println("Main Ended");
    }
}