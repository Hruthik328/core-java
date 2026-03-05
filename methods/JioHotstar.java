class JioHotstar {

    static void registerUser(String firstName, String lastName, String dob,
                             int age, long phoneNumber,
                             String email, String password,
                             String subscriptionPlan, String preferredLanguage) {

        System.out.println("JioHotstar Account Created Successfully");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("DOB: " + dob);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        System.out.println("Subscription Plan: " + subscriptionPlan);
        System.out.println("Preferred Language: " + preferredLanguage);
    }
}