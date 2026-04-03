class HungamaExecutor {

    public static void main(String[] args) {

        Hungama ref = new Hungama();

        boolean added = ref.addShow("Comedy Nights");
        System.out.println(added);

        added = ref.addShow("Dance India Dance");
        System.out.println(added);

        added = ref.addShow("Indian Idol");
        System.out.println(added);

        added = ref.addShow("Bigg Boss");
        System.out.println(added);

        added = ref.addShow("Kapil Sharma Show");
        System.out.println(added);

        added = ref.addShow("Roadies");
        System.out.println(added);

        added = ref.addShow("Splitsvilla");
        System.out.println(added);

        added = ref.addShow("Sa Re Ga Ma Pa");
        System.out.println(added);

        added = ref.addShow("MasterChef");
        System.out.println(added);

        added = ref.addShow("Super Dancer");
        System.out.println(added);

        added = ref.addShow("Fear Factor");
        System.out.println(added);

        added = ref.addShow("Dance Plus");
        System.out.println(added);

        added = ref.addShow("India's Got Talent");
        System.out.println(added);

        added = ref.addShow("KBC");
        System.out.println(added);

        ref.getAddShows();
    }
}