class House {

    String indoorGames[] = new String[6];
    int index;

    public boolean addGame(String game) {
        boolean isGameAdded = false;

        if (index < indoorGames.length) {
            if (game != null && !game.isEmpty()) {

                indoorGames[index++] = game;
                isGameAdded = true;

            } else {
                System.out.println(game + " is not valid");
            }
        } else {
            System.out.println("Games list is full");
        }

        return isGameAdded;
    }

    public void getAddGames() {
        for (String game : indoorGames)
            System.out.println(game);
    }
}