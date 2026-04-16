class DasaraElephantRunner {
    public static void main(String[] args) {

        DasaraElephant elephantOne = new DasaraElephant();
        elephantOne.elephantId = 1;
        elephantOne.name = "Abhimanyu";
        elephantOne.height = 2.8;
        elephantOne.weight = 5000;

        DasaraElephant elephantTwo = new DasaraElephant();
        elephantTwo.elephantId = 2;
        elephantTwo.name = "Arjuna";
        elephantTwo.height = 2.9;
        elephantTwo.weight = 5200;

        DasaraElephant elephantThree = new DasaraElephant();
        elephantThree.elephantId = 3;
        elephantThree.name = "Balarama";
        elephantThree.height = 2.7;
        elephantThree.weight = 4900;

        DasaraElephant elephantFour = new DasaraElephant();
        elephantFour.elephantId = 4;
        elephantFour.name = "Krishna";
        elephantFour.height = 2.6;
        elephantFour.weight = 4800;

        DasaraElephant elephantFive = new DasaraElephant();
        elephantFive.elephantId = 5;
        elephantFive.name = "Gopi";
        elephantFive.height = 2.5;
        elephantFive.weight = 4700;

        DasaraElephant elephantSix = new DasaraElephant();
        elephantSix.elephantId = 6;
        elephantSix.name = "Rama";
        elephantSix.height = 2.8;
        elephantSix.weight = 5100;

        DasaraElephant elephantSeven = new DasaraElephant();
        elephantSeven.elephantId = 7;
        elephantSeven.name = "Eshwara";
        elephantSeven.height = 2.9;
        elephantSeven.weight = 5300;

        DasaraElephant elephantEight = new DasaraElephant();
        elephantEight.elephantId = 8;
        elephantEight.name = "Mahendra";
        elephantEight.height = 2.7;
        elephantEight.weight = 4950;

        DasaraElephant elephantNine = new DasaraElephant();
        elephantNine.elephantId = 9;
        elephantNine.name = "Kaveri";
        elephantNine.height = 2.6;
        elephantNine.weight = 4800;

        DasaraElephant elephantTen = new DasaraElephant();
        elephantTen.elephantId = 10;
        elephantTen.name = "Lakshmi";
        elephantTen.height = 2.5;
        elephantTen.weight = 4700;

        DasaraElephant elephants[] = new DasaraElephant[10];

        elephants[0] = elephantOne;
        elephants[1] = elephantTwo;
        elephants[2] = elephantThree;
        elephants[3] = elephantFour;
        elephants[4] = elephantFive;
        elephants[5] = elephantSix;
        elephants[6] = elephantSeven;
        elephants[7] = elephantEight;
        elephants[8] = elephantNine;
        elephants[9] = elephantTen;

        for (DasaraElephant e : elephants) {
            System.out.println("ID: " + e.elephantId);
            System.out.println("Name: " + e.name);
            System.out.println("Height: " + e.height + " meters");
            System.out.println("Weight: " + e.weight + " kg");
        }
    }
}