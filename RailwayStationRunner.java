class RailwayStationRunner {
    public static void main(String[] args) {

        RailwayStation stationOne = new RailwayStation();
        stationOne.stationId = 1;
        stationOne.stationName = "KSR Bengaluru";
        stationOne.city = "Bangalore";

        RailwayStation stationTwo = new RailwayStation();
        stationTwo.stationId = 2;
        stationTwo.stationName = "Mysuru Junction";
        stationTwo.city = "Mysore";

        RailwayStation stationThree = new RailwayStation();
        stationThree.stationId = 3;
        stationThree.stationName = "Hubballi Junction";
        stationThree.city = "Hubli";

        RailwayStation stationFour = new RailwayStation();
        stationFour.stationId = 4;
        stationFour.stationName = "Mangaluru Central";
        stationFour.city = "Mangalore";

        RailwayStation stationFive = new RailwayStation();
        stationFive.stationId = 5;
        stationFive.stationName = "Belagavi";
        stationFive.city = "Belgaum";

        RailwayStation stationSix = new RailwayStation();
        stationSix.stationId = 6;
        stationSix.stationName = "Shivamogga Town";
        stationSix.city = "Shimoga";

        RailwayStation stationSeven = new RailwayStation();
        stationSeven.stationId = 7;
        stationSeven.stationName = "Ballari Junction";
        stationSeven.city = "Bellary";

        RailwayStation stationEight = new RailwayStation();
        stationEight.stationId = 8;
        stationEight.stationName = "Dharwad";
        stationEight.city = "Dharwad";

        RailwayStation stationNine = new RailwayStation();
        stationNine.stationId = 9;
        stationNine.stationName = "Tumakuru";
        stationNine.city = "Tumkur";

        RailwayStation stationTen = new RailwayStation();
        stationTen.stationId = 10;
        stationTen.stationName = "Davangere";
        stationTen.city = "Davangere";

        RailwayStation stations[] = new RailwayStation[10];

        stations[0] = stationOne;
        stations[1] = stationTwo;
        stations[2] = stationThree;
        stations[3] = stationFour;
        stations[4] = stationFive;
        stations[5] = stationSix;
        stations[6] = stationSeven;
        stations[7] = stationEight;
        stations[8] = stationNine;
        stations[9] = stationTen;

        for (RailwayStation s : stations) {
            System.out.println("ID: " + s.stationId);
            System.out.println("Station: " + s.stationName);
            System.out.println("City: " + s.city);
        }
    }
}