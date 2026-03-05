class WalletExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = Wallet.getBrand();
        System.out.println("Brand: " + brand);

        String model = Wallet.getModel();
        System.out.println("Model: " + model);

        String color = Wallet.getColor();
        System.out.println("Color: " + color);

        String department = Wallet.getDepartment();
        System.out.println("Department: " + department);

        String manufacturer = Wallet.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String country = Wallet.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        String dimensions = Wallet.getDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String asin = Wallet.getASIN();
        System.out.println("ASIN: " + asin);

        System.out.println("Main Ended");
    }
}