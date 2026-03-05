class PhilipsTorchExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = PhilipsTorch.getBrand();
        System.out.println("Brand: " + brand);

        String name = PhilipsTorch.getProductName();
        System.out.println("Product Name: " + name);

        String features = PhilipsTorch.getSpecialFeatures();
        System.out.println("Special Features: " + features);

        String color = PhilipsTorch.getColor();
        System.out.println("Color: " + color);

        String power = PhilipsTorch.getPowerSource();
        System.out.println("Power Source: " + power);

        String lightType = PhilipsTorch.getLightSourceType();
        System.out.println("Light Source Type: " + lightType);

        String material = PhilipsTorch.getMaterial();
        System.out.println("Material: " + material);

        String brightness = PhilipsTorch.getBrightness();
        System.out.println("White Brightness: " + brightness);

        String components = PhilipsTorch.getIncludedComponents();
        System.out.println("Included Components: " + components);

        String dimensions = PhilipsTorch.getDimensions();
        System.out.println("Product Dimensions: " + dimensions);

        String voltage = PhilipsTorch.getVoltage();
        System.out.println("Voltage: " + voltage);

        String batteryComp = PhilipsTorch.getBatteryComposition();
        System.out.println("Battery Composition: " + batteryComp);

        String weight = PhilipsTorch.getItemWeight();
        System.out.println("Item Weight: " + weight);

        String numBatteries = PhilipsTorch.getNumberOfBatteries();
        System.out.println("Number of Batteries: " + numBatteries);

        String waterRes = PhilipsTorch.getWaterResistance();
        System.out.println("Water Resistance Level: " + waterRes);

        String maxOutput = PhilipsTorch.getMaxLightOutput();
        System.out.println("Light Output Maximum: " + maxOutput);

        String batteryDesc = PhilipsTorch.getBatteryDescription();
        System.out.println("Battery Description: " + batteryDesc);

        String style = PhilipsTorch.getStyle();
        System.out.println("Style: " + style);

        String wattage = PhilipsTorch.getLightWattage();
        System.out.println("Light Source Wattage: " + wattage);

        String mount = PhilipsTorch.getMountingType();
        System.out.println("Mounting Type: " + mount);

        String uses = PhilipsTorch.getRecommendedUses();
        System.out.println("Recommended Uses: " + uses);

        String manufacturer = PhilipsTorch.getManufacturer();
        System.out.println("Manufacturer: " + manufacturer);

        String size = PhilipsTorch.getSize();
        System.out.println("Size: " + size);

        String partNumber = PhilipsTorch.getPartNumber();
        System.out.println("Part Number: " + partNumber);

        String numItems = PhilipsTorch.getNumberOfItems();
        System.out.println("Number of Items: " + numItems);

        String shape = PhilipsTorch.getShape();
        System.out.println("Shape: " + shape);

        String numLights = PhilipsTorch.getNumberOfLights();
        System.out.println("Number of Lights: " + numLights);

        String batteriesIncluded = PhilipsTorch.isBatteriesIncluded();
        System.out.println("Batteries Included: " + batteriesIncluded);

        String batteriesRequired = PhilipsTorch.isBatteriesRequired();
        System.out.println("Batteries Required: " + batteriesRequired);

        String totalWattage = PhilipsTorch.getWattage();
        System.out.println("Wattage: " + totalWattage);

        System.out.println("Main Ended");
    }
}