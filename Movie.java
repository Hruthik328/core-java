class Movie {

    String cast[] = new String[9];
    int index;

    public boolean addCast(String castName) {
        boolean isCastAdded = false;

        if (index < cast.length) {
            if (castName != null && !castName.isEmpty()) {

                cast[index++] = castName;
                isCastAdded = true;

            } else {
                System.out.println(castName + " is not valid");
            }
        } else {
            System.out.println("Cast list is full");
        }

        return isCastAdded;
    }

    public void getAddCast() {
        for (String castName : cast)
            System.out.println(castName);
    }
}