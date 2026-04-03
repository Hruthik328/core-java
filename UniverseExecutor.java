class UniverseExecutor {

    public static void main(String[] args) {

        Universe ref = new Universe();

        boolean added = ref.addGalaxy("Milky Way");
        System.out.println(added);

        added = ref.addGalaxy("Andromeda");
        System.out.println(added);

        added = ref.addGalaxy("Triangulum");
        System.out.println(added);

        added = ref.addGalaxy("Whirlpool");
        System.out.println(added);

        added = ref.addGalaxy("Sombrero");
        System.out.println(added);

        added = ref.addGalaxy("Pinwheel");
        System.out.println(added);

        added = ref.addGalaxy("Cartwheel");
        System.out.println(added);

        added = ref.addGalaxy("Black Eye Galaxy");
        System.out.println(added);

        added = ref.addGalaxy("Sunflower Galaxy");
        System.out.println(added);

        added = ref.addGalaxy("Cigar Galaxy");
        System.out.println(added);

        added = ref.addGalaxy("Large Magellanic Cloud");
        System.out.println(added);

        ref.getAddGalaxies();
    }
}