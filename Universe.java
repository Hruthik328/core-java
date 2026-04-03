class Universe {

    String galaxies[] = new String[11];
    int index;

    public boolean addGalaxy(String galaxy) {
        boolean isGalaxyAdded = false;

        if (index < galaxies.length) {
            if (galaxy != null && !galaxy.isEmpty()) {

                galaxies[index++] = galaxy;
                isGalaxyAdded = true;

            } else {
                System.out.println(galaxy + " is not valid");
            }
        } else {
            System.out.println("Galaxies list is full");
        }

        return isGalaxyAdded;
    }

    public void getAddGalaxies() {
        for (String galaxy : galaxies)
            System.out.println(galaxy);
    }
}