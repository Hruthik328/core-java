class Microsoft365 {

    public static String getProductName() {
        System.out.println("getProductName() invoked");
        return "Microsoft 365 Personal - 1 TB Cloud Storage, Advanced Security, Innovative Apps with AI - 12-Month Subscription";
    }

    public static String getDeliveryType() {
        System.out.println("getDeliveryType() invoked");
        return "Email delivery in 2 hours (No CD)";
    }

    public static int getMaxDevices() {
        System.out.println("getMaxDevices() invoked");
        return 1;
    }

    public static String getComputerPlatform() {
        System.out.println("getComputerPlatform() invoked");
        return "Windows";
    }

    public static String getSubscriptionTerm() {
        System.out.println("getSubscriptionTerm() invoked");
        return "Microsoft";
    }

    public static String getGenre() {
        System.out.println("getGenre() invoked");
        return "Office Software";
    }

    public static String getSystemRequirements() {
        System.out.println("getSystemRequirements() invoked");
        return "Windows";
    }

    public static String getManufacturer() {
        System.out.println("getManufacturer() invoked");
        return "Microsoft";
    }

    public static String getCountryOfOrigin() {
        System.out.println("getCountryOfOrigin() invoked");
        return "USA";
    }
}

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