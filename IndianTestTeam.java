class IndianTestTeam {

    String playerNames[] = new String[11];
    int index;

    public boolean addPlayer(String playerName) {
        boolean isPlayerAdded = false;

        if (index < playerNames.length) {
            if (playerName != null && !playerName.isEmpty()) {

                playerNames[index++] = playerName;
                isPlayerAdded = true;

            } else {
                System.out.println(playerName + " is not valid");
            }
        } else {
            System.out.println("Player list is full");
        }

        return isPlayerAdded;
    }

    public void getAddPlayers() {
        for (String playerName : playerNames)
            System.out.println(playerName);
    }
}