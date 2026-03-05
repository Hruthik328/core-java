class ProductDetails {


  
        static String brand = "LG";
        static String model = "LGL105-KAFS8";
        static double capacityKg = 14.5;
        static String installationType = "Freestanding";
        static String partNumber = "LGL105-KAFS8";
        static String specialFeatures = "Balance clean Pulsator, Magic filter, NZP, Oceanus Wave Drum, Ultra Air Fresh";
        static String colour = "White";
        static String controlConsole = "Push Button";
        
		
		public static void main(String[] args) {
		
		String brand = "Haier";
        String model = "ETL105-CAFS8";
        double capacityKg = 10.5;
        installationType = "Freestanding";
        String partNumber = "ETL105-CAFS8";
        String specialFeatures = "Balance clean Pulsator, Magic filter, NZP, Oceanus Wave Drum, Ultra Air Fresh";
        String colour = "Black";
        String controlConsole = "Push Button";

        
        System.out.println("Brand: " + ProductDetails.brand);
        System.out.println("Model: " + ProductDetails.model);
        System.out.println("Capacity: " + ProductDetails.capacityKg + " Kg");
        System.out.println("Installation Type: " + ProductDetails.installationType);
        System.out.println("Part Number: " + ProductDetails.partNumber);
        System.out.println("Special Features: " + ProductDetails.specialFeatures);
        System.out.println("Colour: " + ProductDetails.colour);
        System.out.println("Control Console: " + ProductDetails.controlConsole);
		
		System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Capacity: " + capacityKg + " Kg");
        System.out.println("Installation Type: " + installationType);
        System.out.println("Part Number: " + partNumber);
        System.out.println("Special Features: " + specialFeatures);
        System.out.println("Colour: " + colour);
        System.out.println("Control Console: " + controlConsole);
    }
}
