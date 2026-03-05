class JarApp {

    static void registerUser(String firstName, String lastName, String dob,
                             int age, long phoneNumber,
                             String emailId, String password) {

        System.out.println("Jar App Account Registered Successfully");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("DOB: " + dob);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Email: " + emailId);
        System.out.println("Password: " + password);
        System.out.println("--------------------------------------");
    }
}