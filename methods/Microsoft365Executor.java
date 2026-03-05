class Microsoft365Executor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String name = Microsoft365.getProductName();
        System.out.println("Product Name: " + name);

        String delivery = Microsoft365.getDeliveryType();
        System.out.println("Delivery Type: " + delivery);

        int devices = Microsoft365.getMaxDevices();
        System.out.println("Max Supported Devices: " + devices);

        String platform = Microsoft365.getComputerPlatform();
        System.out.println("Computer Platform: " + platform);

        String term = Microsoft365.getSubscriptionTerm();
        System.out.println("Subscription Term: " + term);

        String genre = Microsoft365.getGenre();
        System.out.println("Genre: " + genre);

        String requirements = Microsoft365.getSystemRequirements();
        System.out.println("System Requirements: " + requirements);

        String manufacturer = Microsoft365.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String country = Microsoft365.getCountryOfOrigin();
        System.out.println("Country of Origin: " + country);

        System.out.println("Main Ended");
    }
}