class TapoCameraExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = TapoCamera.getBrand();
        System.out.println("Brand: " + brand);

        String name = TapoCamera.getProductName();
        System.out.println("Product Name: " + name);

        String model = TapoCamera.getModelName();
        System.out.println("Model Name: " + model);

        String uses = TapoCamera.getRecommendedUses();
        System.out.println("Recommended Uses: " + uses);

        String connectivityTech = TapoCamera.getConnectivityTechnology();
        System.out.println("Connectivity Technology: " + connectivityTech);

        String features = TapoCamera.getSpecialFeatures();
        System.out.println("Special Features: " + features);

        String usage = TapoCamera.getUsage();
        System.out.println("Indoor/Outdoor Usage: " + usage);

        String devices = TapoCamera.getCompatibleDevices();
        System.out.println("Compatible Devices: " + devices);

        String power = TapoCamera.getPowerSource();
        System.out.println("Power Source: " + power);

        String protocol = TapoCamera.getConnectivityProtocol();
        System.out.println("Connectivity Protocol: " + protocol);

        String controller = TapoCamera.getControllerType();
        System.out.println("Controller Type: " + controller);

        System.out.println("Main Ended");
    }
}