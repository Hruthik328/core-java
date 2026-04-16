class EarphoneRunner {
    public static void main(String[] args) {

        Earphone earphoneOne = new Earphone();
        earphoneOne.earphoneId = 1;
        earphoneOne.brand = "Boat";
        earphoneOne.type = "Wired";

        Earphone earphoneTwo = new Earphone();
        earphoneTwo.earphoneId = 2;
        earphoneTwo.brand = "JBL";
        earphoneTwo.type = "Wireless";

        Earphone earphoneThree = new Earphone();
        earphoneThree.earphoneId = 3;
        earphoneThree.brand = "Sony";
        earphoneThree.type = "Bluetooth";

        Earphone earphoneFour = new Earphone();
        earphoneFour.earphoneId = 4;
        earphoneFour.brand = "Realme";
        earphoneFour.type = "Wired";

        Earphone earphoneFive = new Earphone();
        earphoneFive.earphoneId = 5;
        earphoneFive.brand = "OnePlus";
        earphoneFive.type = "Wireless";

        Earphone earphoneSix = new Earphone();
        earphoneSix.earphoneId = 6;
        earphoneSix.brand = "Samsung";
        earphoneSix.type = "Bluetooth";

        Earphone earphoneSeven = new Earphone();
        earphoneSeven.earphoneId = 7;
        earphoneSeven.brand = "Noise";
        earphoneSeven.type = "Wireless";

        Earphone earphoneEight = new Earphone();
        earphoneEight.earphoneId = 8;
        earphoneEight.brand = "Boult";
        earphoneEight.type = "Bluetooth";

        Earphone earphoneNine = new Earphone();
        earphoneNine.earphoneId = 9;
        earphoneNine.brand = "Skullcandy";
        earphoneNine.type = "Wired";

        Earphone earphoneTen = new Earphone();
        earphoneTen.earphoneId = 10;
        earphoneTen.brand = "Oppo";
        earphoneTen.type = "Wireless";

        Earphone earphones[] = new Earphone[10];

        earphones[0] = earphoneOne;
        earphones[1] = earphoneTwo;
        earphones[2] = earphoneThree;
        earphones[3] = earphoneFour;
        earphones[4] = earphoneFive;
        earphones[5] = earphoneSix;
        earphones[6] = earphoneSeven;
        earphones[7] = earphoneEight;
        earphones[8] = earphoneNine;
        earphones[9] = earphoneTen;

        for (Earphone e : earphones) {
            System.out.println("ID: " + e.earphoneId);
            System.out.println("Brand: " + e.brand);
            System.out.println("Type: " + e.type);
        }
    }
}