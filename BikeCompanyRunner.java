class BikeCompanyRunner {
    public static void main(String[] args) {

        BikeCompany bikeCompanyOne = new BikeCompany();
        bikeCompanyOne.companyId = 1;
        bikeCompanyOne.companyName = "Hero";
        bikeCompanyOne.bikeType = "Commuter";

        BikeCompany bikeCompanyTwo = new BikeCompany();
        bikeCompanyTwo.companyId = 2;
        bikeCompanyTwo.companyName = "Honda";
        bikeCompanyTwo.bikeType = "Sport";

        BikeCompany bikeCompanyThree = new BikeCompany();
        bikeCompanyThree.companyId = 3;
        bikeCompanyThree.companyName = "Yamaha";
        bikeCompanyThree.bikeType = "Sport";

        BikeCompany bikeCompanyFour = new BikeCompany();
        bikeCompanyFour.companyId = 4;
        bikeCompanyFour.companyName = "Bajaj";
        bikeCompanyFour.bikeType = "Cruiser";

        BikeCompany bikeCompanyFive = new BikeCompany();
        bikeCompanyFive.companyId = 5;
        bikeCompanyFive.companyName = "TVS";
        bikeCompanyFive.bikeType = "Commuter";

        BikeCompany bikeCompanySix = new BikeCompany();
        bikeCompanySix.companyId = 6;
        bikeCompanySix.companyName = "Royal Enfield";
        bikeCompanySix.bikeType = "Cruiser";

        BikeCompany bikeCompanySeven = new BikeCompany();
        bikeCompanySeven.companyId = 7;
        bikeCompanySeven.companyName = "KTM";
        bikeCompanySeven.bikeType = "Sport";

        BikeCompany bikeCompanyEight = new BikeCompany();
        bikeCompanyEight.companyId = 8;
        bikeCompanyEight.companyName = "Suzuki";
        bikeCompanyEight.bikeType = "Commuter";

        BikeCompany bikeCompanyNine = new BikeCompany();
        bikeCompanyNine.companyId = 9;
        bikeCompanyNine.companyName = "Mahindra";
        bikeCompanyNine.bikeType = "Electric";

        BikeCompany bikeCompanyTen = new BikeCompany();
        bikeCompanyTen.companyId = 10;
        bikeCompanyTen.companyName = "Ather";
        bikeCompanyTen.bikeType = "Electric";

        BikeCompany companies[] = new BikeCompany[10];

        companies[0] = bikeCompanyOne;
        companies[1] = bikeCompanyTwo;
        companies[2] = bikeCompanyThree;
        companies[3] = bikeCompanyFour;
        companies[4] = bikeCompanyFive;
        companies[5] = bikeCompanySix;
        companies[6] = bikeCompanySeven;
        companies[7] = bikeCompanyEight;
        companies[8] = bikeCompanyNine;
        companies[9] = bikeCompanyTen;

        for (BikeCompany bc : companies) {
            System.out.println("ID: " + bc.companyId);
            System.out.println("Company: " + bc.companyName);
            System.out.println("Type: " + bc.bikeType);
        }
    }
}