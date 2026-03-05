class ShoeExecutor {

    public static void main(String[] args) {

        System.out.println("Main Started");

        String brand = Shoe.getBrand();
        System.out.println("Brand: " + brand);

        String model = Shoe.getModel();
        System.out.println("Model: " + model);

        String color = Shoe.getColor();
        System.out.println("Color: " + color);

        String heelType = Shoe.getHeelType();
        System.out.println("Heel Type: " + heelType);

        String sportType = Shoe.getSportType();
        System.out.println("Sport Type: " + sportType);

        String closure = Shoe.getClosureType();
        System.out.println("Closure Type: " + closure);

        System.out.println("Main Ended");
    }
}