class GooglePay {

    static void registerUser(String firstName, String lastName, String dob,
                             int age, long phoneNumber,
                             String email, String bankName,
                             String upiId) {

        System.out.println("Google Pay Account Created Successfully");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("DOB: " + dob);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("Bank: " + bankName);
        System.out.println("UPI ID: " + upiId);
    }
}