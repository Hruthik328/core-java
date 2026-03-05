class WhatsApp {

    static void registerUser(String firstName, String lastName, String dob,
                             int age, long phoneNumber,
                             String status, String privacySetting) {

        System.out.println("WhatsApp Account Created Successfully");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("DOB: " + dob);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Status: " + status);
        System.out.println("Privacy: " + privacySetting);
    }
}