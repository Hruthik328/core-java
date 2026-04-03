class HouseExecutor {

    public static void main(String[] args) {

        House ref = new House();

        boolean added = ref.addGame("Chess");
        System.out.println(added);

        added = ref.addGame("Carrom");
        System.out.println(added);

        added = ref.addGame("Ludo");
        System.out.println(added);

        added = ref.addGame("Table Tennis");
        System.out.println(added);

        added = ref.addGame("Cards");
        System.out.println(added);

        added = ref.addGame("Puzzle");
        System.out.println(added);

        ref.getAddGames();
    }
}