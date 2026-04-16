class PowerBankRunner {
    public static void main(String[] args) {

        PowerBank powerBankOne = new PowerBank();
        powerBankOne.powerBankId = 1;
        powerBankOne.brand = "Mi";
        powerBankOne.capacity = "10000mAh";

        PowerBank powerBankTwo = new PowerBank();
        powerBankTwo.powerBankId = 2;
        powerBankTwo.brand = "Realme";
        powerBankTwo.capacity = "20000mAh";

        PowerBank powerBankThree = new PowerBank();
        powerBankThree.powerBankId = 3;
        powerBankThree.brand = "Ambrane";
        powerBankThree.capacity = "15000mAh";

        PowerBank powerBankFour = new PowerBank();
        powerBankFour.powerBankId = 4;
        powerBankFour.brand = "Boat";
        powerBankFour.capacity = "10000mAh";

        PowerBank powerBankFive = new PowerBank();
        powerBankFive.powerBankId = 5;
        powerBankFive.brand = "Samsung";
        powerBankFive.capacity = "20000mAh";

        PowerBank powerBankSix = new PowerBank();
        powerBankSix.powerBankId = 6;
        powerBankSix.brand = "Syska";
        powerBankSix.capacity = "15000mAh";

        PowerBank powerBankSeven = new PowerBank();
        powerBankSeven.powerBankId = 7;
        powerBankSeven.brand = "OnePlus";
        powerBankSeven.capacity = "10000mAh";

        PowerBank powerBankEight = new PowerBank();
        powerBankEight.powerBankId = 8;
        powerBankEight.brand = "Anker";
        powerBankEight.capacity = "20000mAh";

        PowerBank powerBankNine = new PowerBank();
        powerBankNine.powerBankId = 9;
        powerBankNine.brand = "Redmi";
        powerBankNine.capacity = "10000mAh";

        PowerBank powerBankTen = new PowerBank();
        powerBankTen.powerBankId = 10;
        powerBankTen.brand = "Portronics";
        powerBankTen.capacity = "15000mAh";

        PowerBank powerBanks[] = new PowerBank[10];

        powerBanks[0] = powerBankOne;
        powerBanks[1] = powerBankTwo;
        powerBanks[2] = powerBankThree;
        powerBanks[3] = powerBankFour;
        powerBanks[4] = powerBankFive;
        powerBanks[5] = powerBankSix;
        powerBanks[6] = powerBankSeven;
        powerBanks[7] = powerBankEight;
        powerBanks[8] = powerBankNine;
        powerBanks[9] = powerBankTen;

        for (PowerBank p : powerBanks) {
            System.out.println("ID: " + p.powerBankId);
            System.out.println("Brand: " + p.brand);
            System.out.println("Capacity: " + p.capacity);
        }
    }
}