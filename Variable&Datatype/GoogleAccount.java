class GoogleAccount {

    static void createAccount(String firstName, String lastName, String dob,
                              int age, long phoneNumber,
                              String gmailId, String password,
                              String gender) {

        System.out.println("Google Account Created Successfully");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("DOB: " + dob);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Gmail ID: " + gmailId);
        System.out.println("Password: " + password);
        System.out.println("Gender: " + gender);
    }
}