class TripExecutor {

    public static void main(String[] args) {

        Trip ref = new Trip();

        boolean added = ref.addPlace("Goa");
        System.out.println(added);

        added = ref.addPlace("Manali");
        System.out.println(added);

        added = ref.addPlace("Ooty");
        System.out.println(added);

        added = ref.addPlace("Coorg");
        System.out.println(added);

        added = ref.addPlace("Mysore");
        System.out.println(added);

        added = ref.addPlace("Kerala");
        System.out.println(added);

        added = ref.addPlace("Kodaikanal");
        System.out.println(added);

        added = ref.addPlace("Hyderabad");
        System.out.println(added);

        added = ref.addPlace("Delhi");
        System.out.println(added);

        added = ref.addPlace("Agra");
        System.out.println(added);

        added = ref.addPlace("Jaipur");
        System.out.println(added);

        added = ref.addPlace("Mumbai");
        System.out.println(added);

        added = ref.addPlace("Bangalore");
        System.out.println(added);

        ref.getAddPlaces();
    }
}