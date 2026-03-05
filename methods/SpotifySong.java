class SpotifySong {

    static void registerUser(String firstName, String lastName, String dob,
                             int age, long phoneNumber,
                             String email, String password, String language) {

        System.out.println("Spotify Account Created Successfully");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("DOB: " + dob);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("Password: " + password);
        System.out.println("Language: " + language);
    }
}