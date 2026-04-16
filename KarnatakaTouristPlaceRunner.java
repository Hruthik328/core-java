class KarnatakaTouristPlaceRunner {
    public static void main(String[] args) {

        KarnatakaTouristPlace placeOne = new KarnatakaTouristPlace();
        placeOne.placeId = 1;
        placeOne.placeName = "Mysore Palace";
        placeOne.district = "Mysore";

        KarnatakaTouristPlace placeTwo = new KarnatakaTouristPlace();
        placeTwo.placeId = 2;
        placeTwo.placeName = "Hampi";
        placeTwo.district = "Vijayanagara";

        KarnatakaTouristPlace placeThree = new KarnatakaTouristPlace();
        placeThree.placeId = 3;
        placeThree.placeName = "Coorg";
        placeThree.district = "Kodagu";

        KarnatakaTouristPlace placeFour = new KarnatakaTouristPlace();
        placeFour.placeId = 4;
        placeFour.placeName = "Chikmagalur";
        placeFour.district = "Chikmagalur";

        KarnatakaTouristPlace placeFive = new KarnatakaTouristPlace();
        placeFive.placeId = 5;
        placeFive.placeName = "Jog Falls";
        placeFive.district = "Shimoga";

        KarnatakaTouristPlace placeSix = new KarnatakaTouristPlace();
        placeSix.placeId = 6;
        placeSix.placeName = "Gokarna";
        placeSix.district = "Uttara Kannada";

        KarnatakaTouristPlace placeSeven = new KarnatakaTouristPlace();
        placeSeven.placeId = 7;
        placeSeven.placeName = "Badami";
        placeSeven.district = "Bagalkot";

        KarnatakaTouristPlace placeEight = new KarnatakaTouristPlace();
        placeEight.placeId = 8;
        placeEight.placeName = "Udupi";
        placeEight.district = "Udupi";

        KarnatakaTouristPlace placeNine = new KarnatakaTouristPlace();
        placeNine.placeId = 9;
        placeNine.placeName = "Belur";
        placeNine.district = "Hassan";

        KarnatakaTouristPlace placeTen = new KarnatakaTouristPlace();
        placeTen.placeId = 10;
        placeTen.placeName = "Halebidu";
        placeTen.district = "Hassan";

        KarnatakaTouristPlace places[] = new KarnatakaTouristPlace[10];

        places[0] = placeOne;
        places[1] = placeTwo;
        places[2] = placeThree;
        places[3] = placeFour;
        places[4] = placeFive;
        places[5] = placeSix;
        places[6] = placeSeven;
        places[7] = placeEight;
        places[8] = placeNine;
        places[9] = placeTen;

        for (KarnatakaTouristPlace p : places) {
            System.out.println("ID: " + p.placeId);
            System.out.println("Place: " + p.placeName);
            System.out.println("District: " + p.district);
        }
    }
}