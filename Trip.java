class Trip {

    String places[] = new String[13];
    int index;

    public boolean addPlace(String place) {
        boolean isPlaceAdded = false;

        if (index < places.length) {
            if (place != null && !place.isEmpty()) {

                places[index++] = place;
                isPlaceAdded = true;

            } else {
                System.out.println(place + " is not valid");
            }
        } else {
            System.out.println("Places list is full");
        }

        return isPlaceAdded;
    }

    public void getAddPlaces() {
        for (String place : places)
            System.out.println(place);
    }
}