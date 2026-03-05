class VyomBankApp {

    static void registerUser(String firstName, String lastName, String dob,
                             int age, long phoneNumber,
                             String emailId, String password,
                             long accountNumber, String ifscCode) {

        System.out.println("Vyom 2.0 Bank Account Registered Successfully");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("DOB: " + dob);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Email: " + emailId);
        System.out.println("Password: " + password);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("IFSC Code: " + ifscCode);
    }
}