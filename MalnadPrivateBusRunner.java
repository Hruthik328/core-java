class MalnadPrivateBusRunner {
    public static void main(String[] args) {

        MalnadPrivateBus busOne = new MalnadPrivateBus();
        busOne.busId = 1;
        busOne.busName = "Navadurga";
        busOne.route = "Shivamogga to Manipal";
        busOne.capacity = 50;

        MalnadPrivateBus busTwo = new MalnadPrivateBus();
        busTwo.busId = 2;
        busTwo.busName = "Gurushakthi";
        busTwo.route = "Thirthahalli to Sagara";
        busTwo.capacity = 45;

        MalnadPrivateBus busThree = new MalnadPrivateBus();
        busThree.busId = 3;
        busThree.busName = "Rajanath";
        busThree.route = "Thirthahalli to Sringeri";
        busThree.capacity = 48;

        MalnadPrivateBus busFour = new MalnadPrivateBus();
        busFour.busId = 4;
        busFour.busName = "Rajalakshmi";
        busFour.route = "Thirthahalli to Nagara";
        busFour.capacity = 52;

        MalnadPrivateBus busFive = new MalnadPrivateBus();
        busFive.busId = 5;
        busFive.busName = "Durgamba";
        busFive.route = "Thirthahalli to Hosanagara";
        busFive.capacity = 46;

        MalnadPrivateBus busSix = new MalnadPrivateBus();
        busSix.busId = 6;
        busSix.busName = "Durgadevi";
        busSix.route = "Thirthahalli to Shivamogga";
        busSix.capacity = 50;

        MalnadPrivateBus busSeven = new MalnadPrivateBus();
        busSeven.busId = 7;
        busSeven.busName = "Shri Ganesh";
        busSeven.route = "Shivamogga to Manipal";
        busSeven.capacity = 44;

        MalnadPrivateBus busEight = new MalnadPrivateBus();
        busEight.busId = 8;
        busEight.busName = "KKB";
        busEight.route = "Thirthahalli to Sagara";
        busEight.capacity = 49;

        MalnadPrivateBus busNine = new MalnadPrivateBus();
        busNine.busId = 9;
        busNine.busName = "TCS";
        busNine.route = "Thirthahalli to Sringeri";
        busNine.capacity = 47;

        MalnadPrivateBus busTen = new MalnadPrivateBus();
        busTen.busId = 10;
        busTen.busName = "Adhishesha";
        busTen.route = "Thirthahalli to Shivamogga";
        busTen.capacity = 53;

        MalnadPrivateBus buses[] = new MalnadPrivateBus[10];

        buses[0] = busOne;
        buses[1] = busTwo;
        buses[2] = busThree;
        buses[3] = busFour;
        buses[4] = busFive;
        buses[5] = busSix;
        buses[6] = busSeven;
        buses[7] = busEight;
        buses[8] = busNine;
        buses[9] = busTen;

        for (MalnadPrivateBus b : buses) {
            System.out.println("ID: " + b.busId);
            System.out.println("Bus Name: " + b.busName);
            System.out.println("Route: " + b.route);
            System.out.println("Capacity: " + b.capacity);
        }
    }
}