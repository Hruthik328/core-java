class SouthIndiaExecutor {

    public static void main(String[] args) {

        SouthIndia ref = new SouthIndia();

        boolean added = ref.addAirport("Kempegowda International Airport");
        System.out.println(added);

        added = ref.addAirport("Chennai International Airport");
        System.out.println(added);

        added = ref.addAirport("Rajiv Gandhi International Airport");
        System.out.println(added);

        added = ref.addAirport("Cochin International Airport");
        System.out.println(added);

        added = ref.addAirport("Trivandrum International Airport");
        System.out.println(added);

        added = ref.addAirport("Mangalore International Airport");
        System.out.println(added);

        added = ref.addAirport("Madurai Airport");
        System.out.println(added);

        added = ref.addAirport("Coimbatore International Airport");
        System.out.println(added);

        added = ref.addAirport("Vijayawada Airport");
        System.out.println(added);

        ref.getAddAirports();
    }
}