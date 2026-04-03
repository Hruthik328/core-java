class SouthIndia {

    String airportNames[] = new String[9];
    int index;

    public boolean addAirport(String airportName) {
        boolean isAirportAdded = false;

        if (index < airportNames.length) {
            if (airportName != null && !airportName.isEmpty()) {

                airportNames[index++] = airportName;
                isAirportAdded = true;

            } else {
                System.out.println(airportName + " is not valid");
            }
        } else {
            System.out.println("Airport list is full");
        }

        return isAirportAdded;
    }

    public void getAddAirports() {
        for (String airportName : airportNames)
            System.out.println(airportName);
    }
}