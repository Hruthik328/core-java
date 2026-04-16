class ChairRunner {
    public static void main(String[] args) {

        Chair chairOne = new Chair();
        chairOne.chairId = 1;
        chairOne.brand = "Nilkamal";
        chairOne.type = "Plastic";

        Chair chairTwo = new Chair();
        chairTwo.chairId = 2;
        chairTwo.brand = "Godrej";
        chairTwo.type = "Wooden";

        Chair chairThree = new Chair();
        chairThree.chairId = 3;
        chairThree.brand = "Ikea";
        chairThree.type = "Office";

        Chair chairFour = new Chair();
        chairFour.chairId = 4;
        chairFour.brand = "Durian";
        chairFour.type = "Recliner";

        Chair chairFive = new Chair();
        chairFive.chairId = 5;
        chairFive.brand = "Cello";
        chairFive.type = "Plastic";

        Chair chairSix = new Chair();
        chairSix.chairId = 6;
        chairSix.brand = "Urban Ladder";
        chairSix.type = "Wooden";

        Chair chairSeven = new Chair();
        chairSeven.chairId = 7;
        chairSeven.brand = "Featherlite";
        chairSeven.type = "Office";

        Chair chairEight = new Chair();
        chairEight.chairId = 8;
        chairEight.brand = "HomeTown";
        chairEight.type = "Recliner";

        Chair chairNine = new Chair();
        chairNine.chairId = 9;
        chairNine.brand = "Pepperfry";
        chairNine.type = "Wooden";

        Chair chairTen = new Chair();
        chairTen.chairId = 10;
        chairTen.brand = "Zuari";
        chairTen.type = "Office";

        Chair chairs[] = new Chair[10];

        chairs[0] = chairOne;
        chairs[1] = chairTwo;
        chairs[2] = chairThree;
        chairs[3] = chairFour;
        chairs[4] = chairFive;
        chairs[5] = chairSix;
        chairs[6] = chairSeven;
        chairs[7] = chairEight;
        chairs[8] = chairNine;
        chairs[9] = chairTen;

        for (Chair c : chairs) {
            System.out.println("ID: " + c.chairId);
            System.out.println("Brand: " + c.brand);
            System.out.println("Type: " + c.type);
        }
    }
}