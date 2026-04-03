class SalonExecutor {

    public static void main(String[] args) {

        Salon ref = new Salon();

        boolean added = ref.addService("Hair Cut");
        System.out.println(added);

        added = ref.addService("Hair Coloring");
        System.out.println(added);

        added = ref.addService("Facial");
        System.out.println(added);

        added = ref.addService("Manicure");
        System.out.println(added);

        added = ref.addService("Pedicure");
        System.out.println(added);

        added = ref.addService("Shaving");
        System.out.println(added);

        added = ref.addService("Hair Spa");
        System.out.println(added);

        ref.getAddServices();
    }
}