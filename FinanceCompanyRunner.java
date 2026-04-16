class FinanceCompanyRunner {
    public static void main(String[] args) {

        FinanceCompany financeCompanyOne = new FinanceCompany();
        financeCompanyOne.companyId = 1;
        financeCompanyOne.companyName = "Bajaj Finance";
        financeCompanyOne.serviceType = "Loans";

        FinanceCompany financeCompanyTwo = new FinanceCompany();
        financeCompanyTwo.companyId = 2;
        financeCompanyTwo.companyName = "HDFC Finance";
        financeCompanyTwo.serviceType = "Insurance";

        FinanceCompany financeCompanyThree = new FinanceCompany();
        financeCompanyThree.companyId = 3;
        financeCompanyThree.companyName = "ICICI Finance";
        financeCompanyThree.serviceType = "Credit Card";

        FinanceCompany financeCompanyFour = new FinanceCompany();
        financeCompanyFour.companyId = 4;
        financeCompanyFour.companyName = "Tata Capital";
        financeCompanyFour.serviceType = "Investments";

        FinanceCompany financeCompanyFive = new FinanceCompany();
        financeCompanyFive.companyId = 5;
        financeCompanyFive.companyName = "Mahindra Finance";
        financeCompanyFive.serviceType = "Vehicle Loans";

        FinanceCompany financeCompanySix = new FinanceCompany();
        financeCompanySix.companyId = 6;
        financeCompanySix.companyName = "Kotak Finance";
        financeCompanySix.serviceType = "Savings";

        FinanceCompany financeCompanySeven = new FinanceCompany();
        financeCompanySeven.companyId = 7;
        financeCompanySeven.companyName = "Axis Finance";
        financeCompanySeven.serviceType = "Loans";

        FinanceCompany financeCompanyEight = new FinanceCompany();
        financeCompanyEight.companyId = 8;
        financeCompanyEight.companyName = "Aditya Birla Finance";
        financeCompanyEight.serviceType = "Insurance";

        FinanceCompany financeCompanyNine = new FinanceCompany();
        financeCompanyNine.companyId = 9;
        financeCompanyNine.companyName = "LIC Finance";
        financeCompanyNine.serviceType = "Housing Loans";

        FinanceCompany financeCompanyTen = new FinanceCompany();
        financeCompanyTen.companyId = 10;
        financeCompanyTen.companyName = "Reliance Finance";
        financeCompanyTen.serviceType = "Investments";

        FinanceCompany companies[] = new FinanceCompany[10];

        companies[0] = financeCompanyOne;
        companies[1] = financeCompanyTwo;
        companies[2] = financeCompanyThree;
        companies[3] = financeCompanyFour;
        companies[4] = financeCompanyFive;
        companies[5] = financeCompanySix;
        companies[6] = financeCompanySeven;
        companies[7] = financeCompanyEight;
        companies[8] = financeCompanyNine;
        companies[9] = financeCompanyTen;

        for (FinanceCompany fc : companies) {
            System.out.println("ID: " + fc.companyId);
            System.out.println("Company: " + fc.companyName);
            System.out.println("Service: " + fc.serviceType);
        }
    }
}