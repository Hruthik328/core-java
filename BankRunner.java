class BankRunner {
    public static void main(String[] args) {

        Bank bankOne = new Bank();
        bankOne.bankId = 1;
        bankOne.bankName = "SBI";
        bankOne.branch = "Bangalore";

        Bank bankTwo = new Bank();
        bankTwo.bankId = 2;
        bankTwo.bankName = "HDFC";
        bankTwo.branch = "Chennai";

        Bank bankThree = new Bank();
        bankThree.bankId = 3;
        bankThree.bankName = "ICICI";
        bankThree.branch = "Hyderabad";

        Bank bankFour = new Bank();
        bankFour.bankId = 4;
        bankFour.bankName = "Axis";
        bankFour.branch = "Mumbai";

        Bank bankFive = new Bank();
        bankFive.bankId = 5;
        bankFive.bankName = "Kotak";
        bankFive.branch = "Delhi";

        Bank bankSix = new Bank();
        bankSix.bankId = 6;
        bankSix.bankName = "Canara";
        bankSix.branch = "Mysore";

        Bank bankSeven = new Bank();
        bankSeven.bankId = 7;
        bankSeven.bankName = "Union Bank";
        bankSeven.branch = "Pune";

        Bank bankEight = new Bank();
        bankEight.bankId = 8;
        bankEight.bankName = "IndusInd";
        bankEight.branch = "Kolkata";

        Bank bankNine = new Bank();
        bankNine.bankId = 9;
        bankNine.bankName = "Bank of Baroda";
        bankNine.branch = "Ahmedabad";

        Bank bankTen = new Bank();
        bankTen.bankId = 10;
        bankTen.bankName = "PNB";
        bankTen.branch = "Jaipur";

        Bank banks[] = new Bank[10];

        banks[0] = bankOne;
        banks[1] = bankTwo;
        banks[2] = bankThree;
        banks[3] = bankFour;
        banks[4] = bankFive;
        banks[5] = bankSix;
        banks[6] = bankSeven;
        banks[7] = bankEight;
        banks[8] = bankNine;
        banks[9] = bankTen;

        for (Bank b : banks) {
            System.out.println("ID: " + b.bankId);
            System.out.println("Bank: " + b.bankName);
            System.out.println("Branch: " + b.branch);
        }
    }
}