class BagRunner {
    public static void main(String[] args) {

        Bag bagOne = new Bag();
        bagOne.bagId = 1;
        bagOne.brand = "Skybags";
        bagOne.color = "Black";

        Bag bagTwo = new Bag();
        bagTwo.bagId = 2;
        bagTwo.brand = "Wildcraft";
        bagTwo.color = "Blue";

        Bag bagThree = new Bag();
        bagThree.bagId = 3;
        bagThree.brand = "American Tourister";
        bagThree.color = "Red";

        Bag bagFour = new Bag();
        bagFour.bagId = 4;
        bagFour.brand = "Puma";
        bagFour.color = "Gray";

        Bag bagFive = new Bag();
        bagFive.bagId = 5;
        bagFive.brand = "Nike";
        bagFive.color = "Green";

        Bag bagSix = new Bag();
        bagSix.bagId = 6;
        bagSix.brand = "Adidas";
        bagSix.color = "White";

        Bag bagSeven = new Bag();
        bagSeven.bagId = 7;
        bagSeven.brand = "Safari";
        bagSeven.color = "Brown";

        Bag bagEight = new Bag();
        bagEight.bagId = 8;
        bagEight.brand = "VIP";
        bagEight.color = "Yellow";

        Bag bagNine = new Bag();
        bagNine.bagId = 9;
        bagNine.brand = "Tommy Hilfiger";
        bagNine.color = "Black";

        Bag bagTen = new Bag();
        bagTen.bagId = 10;
        bagTen.brand = "Fastrack";
        bagTen.color = "Blue";

        Bag bags[] = new Bag[10];

        bags[0] = bagOne;
        bags[1] = bagTwo;
        bags[2] = bagThree;
        bags[3] = bagFour;
        bags[4] = bagFive;
        bags[5] = bagSix;
        bags[6] = bagSeven;
        bags[7] = bagEight;
        bags[8] = bagNine;
        bags[9] = bagTen;

        for (Bag b : bags) {
            System.out.println("ID: " + b.bagId);
            System.out.println("Brand: " + b.brand);
            System.out.println("Color: " + b.color);
        }
    }
}