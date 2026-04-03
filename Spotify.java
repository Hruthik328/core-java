class Spotify {

    String artistNames[] = new String[10];
    int index;

    public boolean addArtist(String artistName) {
        boolean isArtistAdded = false;

        if (index < artistNames.length) {
            if (artistName != null && !artistName.isEmpty()) {

                artistNames[index++] = artistName;
                isArtistAdded = true;

            } else {
                System.out.println(artistName + " is not valid");
            }
        } else {
            System.out.println("Artist list is full");
        }

        return isArtistAdded;
    }

    public void getAddArtists() {
        for (String artistName : artistNames)
            System.out.println(artistName);
    }
}