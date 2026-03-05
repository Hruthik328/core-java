class PhilipsLEDBulbExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = PhilipsLEDBulb.getBrand();
        System.out.println("Brand: " + brand);

        String name = PhilipsLEDBulb.getProductName();
        System.out.println("Product Name: " + name);

        String lightType = PhilipsLEDBulb.getLightType();
        System.out.println("Light Type: " + lightType);

        String features = PhilipsLEDBulb.getSpecialFeatures();
        System.out.println("Special Features: " + features);

        String wattage = PhilipsLEDBulb.getWattage();
        System.out.println("Wattage: " + wattage);

        String shape = PhilipsLEDBulb.getBulbShape();
        System.out.println("Bulb Shape Size: " + shape);

        String base = PhilipsLEDBulb.getBulbBase();
        System.out.println("Bulb Base: " + base);

        String uses = PhilipsLEDBulb.getSpecificUses();
        System.out.println("Specific Uses: " + uses);

        String color = PhilipsLEDBulb.getLightColour();
        System.out.println("Light Colour: " + color);

        String voltage = PhilipsLEDBulb.getVoltage();
        System.out.println("Voltage: " + voltage);

        String quantity = PhilipsLEDBulb.getNetQuantity();
        System.out.println("Net Quantity: " + quantity);

        String colorTemp = PhilipsLEDBulb.getColourTemperature();
        System.out.println("Colour Temperature: " + colorTemp);

        String numItems = PhilipsLEDBulb.getNumberOfItems();
        System.out.println("Number of Items: " + numItems);

        String brightness = PhilipsLEDBulb.getBrightness();
        System.out.println("Brightness: " + brightness);

        String bulbShape = PhilipsLEDBulb.getShape();
        System.out.println("Shape: " + bulbShape);

        String material = PhilipsLEDBulb.getMaterial();
        System.out.println("Material: " + material);

        String usage = PhilipsLEDBulb.getUsage();
        System.out.println("Indoor/Outdoor Usage: " + usage);

        String powerSource = PhilipsLEDBulb.getPowerSource();
        System.out.println("Power Source: " + powerSource);

        String cri = PhilipsLEDBulb.getCRI();
        System.out.println("Colour Rendering Index: " + cri);

        String powerConsumption = PhilipsLEDBulb.getPowerConsumption();
        System.out.println("Power Consumption: " + powerConsumption);

        String sourceType = PhilipsLEDBulb.getLightSourceType();
        System.out.println("Light Source Type: " + sourceType);

        String weight = PhilipsLEDBulb.getItemWeight();
        System.out.println("Item Weight: " + weight);

        System.out.println("Main Ended");
    }
}