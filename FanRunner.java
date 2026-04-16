class FanRunner {
    public static void main(String[] args) {

        Fan fanOne = new Fan();
        fanOne.fanId = 1;
        fanOne.brand = "Usha";
        fanOne.color = "White";

        Fan fanTwo = new Fan();
        fanTwo.fanId = 2;
        fanTwo.brand = "Orient";
        fanTwo.color = "Brown";

        Fan fanThree = new Fan();
        fanThree.fanId = 3;
        fanThree.brand = "Havells";
        fanThree.color = "Black";

        Fan fanFour = new Fan();
        fanFour.fanId = 4;
        fanFour.brand = "Bajaj";
        fanFour.color = "Blue";

        Fan fanFive = new Fan();
        fanFive.fanId = 5;
        fanFive.brand = "Crompton";
        fanFive.color = "Gray";

        Fan fanSix = new Fan();
        fanSix.fanId = 6;
        fanSix.brand = "Luminous";
        fanSix.color = "White";

        Fan fanSeven = new Fan();
        fanSeven.fanId = 7;
        fanSeven.brand = "Anchor";
        fanSeven.color = "Brown";

        Fan fanEight = new Fan();
        fanEight.fanId = 8;
        fanEight.brand = "Polycab";
        fanEight.color = "Black";

        Fan fanNine = new Fan();
        fanNine.fanId = 9;
        fanNine.brand = "Khaitan";
        fanNine.color = "Blue";

        Fan fanTen = new Fan();
        fanTen.fanId = 10;
        fanTen.brand = "Surya";
        fanTen.color = "Gray";

        Fan fans[] = new Fan[10];

        fans[0] = fanOne;
        fans[1] = fanTwo;
        fans[2] = fanThree;
        fans[3] = fanFour;
        fans[4] = fanFive;
        fans[5] = fanSix;
        fans[6] = fanSeven;
        fans[7] = fanEight;
        fans[8] = fanNine;
        fans[9] = fanTen;

        for (Fan f : fans) {
            System.out.println("ID: " + f.fanId);
            System.out.println("Brand: " + f.brand);
            System.out.println("Color: " + f.color);
        }
    }
}


