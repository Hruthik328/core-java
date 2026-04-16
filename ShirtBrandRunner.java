class ShirtBrandRunner {
    public static void main(String[] args) {

        ShirtBrand shirtOne = new ShirtBrand();
        shirtOne.shirtId = 1;
        shirtOne.brandName = "Nike";
        shirtOne.color = "Black";

        ShirtBrand shirtTwo = new ShirtBrand();
        shirtTwo.shirtId = 2;
        shirtTwo.brandName = "Adidas";
        shirtTwo.color = "White";

        ShirtBrand shirtThree = new ShirtBrand();
        shirtThree.shirtId = 3;
        shirtThree.brandName = "Puma";
        shirtThree.color = "Blue";

        ShirtBrand shirtFour = new ShirtBrand();
        shirtFour.shirtId = 4;
        shirtFour.brandName = "Levis";
        shirtFour.color = "Red";

        ShirtBrand shirtFive = new ShirtBrand();
        shirtFive.shirtId = 5;
        shirtFive.brandName = "Zara";
        shirtFive.color = "Green";

        ShirtBrand shirtSix = new ShirtBrand();
        shirtSix.shirtId = 6;
        shirtSix.brandName = "H&M";
        shirtSix.color = "Yellow";

        ShirtBrand shirtSeven = new ShirtBrand();
        shirtSeven.shirtId = 7;
        shirtSeven.brandName = "Roadster";
        shirtSeven.color = "Gray";

        ShirtBrand shirtEight = new ShirtBrand();
        shirtEight.shirtId = 8;
        shirtEight.brandName = "Allen Solly";
        shirtEight.color = "Pink";

        ShirtBrand shirtNine = new ShirtBrand();
        shirtNine.shirtId = 9;
        shirtNine.brandName = "Peter England";
        shirtNine.color = "Brown";

        ShirtBrand shirtTen = new ShirtBrand();
        shirtTen.shirtId = 10;
        shirtTen.brandName = "US Polo";
        shirtTen.color = "Purple";

        ShirtBrand shirts[] = new ShirtBrand[10];

        shirts[0] = shirtOne;
        shirts[1] = shirtTwo;
        shirts[2] = shirtThree;
        shirts[3] = shirtFour;
        shirts[4] = shirtFive;
        shirts[5] = shirtSix;
        shirts[6] = shirtSeven;
        shirts[7] = shirtEight;
        shirts[8] = shirtNine;
        shirts[9] = shirtTen;

        for (ShirtBrand s : shirts) {
            System.out.println("ID: " + s.shirtId);
            System.out.println("Brand: " + s.brandName);
            System.out.println("Color: " + s.color);
        }
    }
}