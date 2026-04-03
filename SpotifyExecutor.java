class SpotifyExecutor {

    public static void main(String[] args) {

        Spotify ref = new Spotify();

        boolean added = ref.addArtist("Arijit Singh");
        System.out.println(added);

        added = ref.addArtist("Anirudh");
        System.out.println(added);

        added = ref.addArtist("A R Rahman");
        System.out.println(added);

        added = ref.addArtist("Sid Sriram");
        System.out.println(added);

        added = ref.addArtist("Shreya Ghoshal");
        System.out.println(added);

        added = ref.addArtist("Sonu Nigam");
        System.out.println(added);

        added = ref.addArtist("Neha Kakkar");
        System.out.println(added);

        added = ref.addArtist("Vishal-Shekhar");
        System.out.println(added);

        added = ref.addArtist("DSP");
        System.out.println(added);

        added = ref.addArtist("Yuvan Shankar Raja");
        System.out.println(added);

        ref.getAddArtists();
    }
}