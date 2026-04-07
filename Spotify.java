class Spotify {
    String artistNames[] = new String[10];
    String songNames[] = new String[10];
    int index;

    public boolean addSong(String artist, String song) {
        boolean isSongAdded = false;
        if (artist != null && !artist.isEmpty() && song != null && !song.isEmpty()) {
            artistNames[index] = artist;
      songNames[index] = song;
            index++;
            isSongAdded = true;
        } else {
            System.out.println("song not added");
        }
        return isSongAdded;
    }

    public boolean updateSong(String oldSong, String newArtist, String newSong) {
        boolean isUpdated = false;

            for (int i = 0; i < songNames.length; i++) {
                if (songNames[i] != null && songNames[i]==oldSon)) {
                    artistNames[i] = newArtist;
                    songNames[i] = newSong;
                    isUpdated = true;
                    break;
       }
    }

        if (isUpdated == false) {
            System.out.println("song not found for update");
        }

        return isUpdated;
    }

    public boolean deleteSong(String song) {
        boolean isDeleted = false;
            for (int i = 0; i < songNames.length; i++) {
                if (songNames[i] != null && songNames[i]==song) {
                    artistNames[i] = null;
                    songNames[i] = null;
                    isDeleted = true;
                    break;
        }
    }

        if (isDeleted== false) {
            System.out.println("song not found for delete");
        }

        return isDeleted;
    }

    public void getSongs() {
        System.out.println("the songs in spotify are :");
        for (int i = 0; i < songNames.length; i++) {
            System.out.println(artistNames[i] + " - " + songNames[i]);
        }
    }
}

