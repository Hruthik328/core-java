class MovieExecutor {

    public static void main(String[] args) {

        Movie ref = new Movie();

        boolean added = ref.addCast("Prabhas");
        System.out.println(added);

        added = ref.addCast("Rana Daggubati");
        System.out.println(added);

        added = ref.addCast("Anushka Shetty");
        System.out.println(added);

        added = ref.addCast("Tamannaah");
        System.out.println(added);

        added = ref.addCast("Ramya Krishnan");
        System.out.println(added);

        added = ref.addCast("Sathyaraj");
        System.out.println(added);

        added = ref.addCast("Nassar");
        System.out.println(added);

        added = ref.addCast("Subbaraju");
        System.out.println(added);

        added = ref.addCast("Adivi Sesh");
        System.out.println(added);

        ref.getAddCast();
    }
}