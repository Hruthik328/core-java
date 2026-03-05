class PrestigeMixerGrinderExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = PrestigeMixerGrinder.getBrand();
        System.out.println("Brand: " + brand);

        String name = PrestigeMixerGrinder.getProductName();
        System.out.println("Product Name: " + name);

        String power = PrestigeMixerGrinder.getPower();
        System.out.println("Power: " + power);

        String jars = PrestigeMixerGrinder.getJars();
        System.out.println("Jars: " + jars);

        String blades = PrestigeMixerGrinder.getBlades();
        System.out.println("Blades: " + blades);

        String color = PrestigeMixerGrinder.getColor();
        System.out.println("Color: " + color);

        String warranty = PrestigeMixerGrinder.getWarranty();
        System.out.println("Warranty: " + warranty);

        String certification = PrestigeMixerGrinder.getCertification();
        System.out.println("Certification: " + certification);

        String dimensions = PrestigeMixerGrinder.getDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String specialFeature = PrestigeMixerGrinder.getSpecialFeature();
        System.out.println("Special Feature: " + specialFeature);

        String capacity = PrestigeMixerGrinder.getCapacity();
        System.out.println("Capacity: " + capacity);

        String controls = PrestigeMixerGrinder.getControlsType();
        System.out.println("Controls Type: " + controls);

        String dishwasherSafe = PrestigeMixerGrinder.isDishwasherSafe();
        System.out.println("Is Dishwasher Safe: " + dishwasherSafe);

        String model = PrestigeMixerGrinder.getModelName();
        System.out.println("Model Name: " + model);

        System.out.println("Main Ended");
    }
}