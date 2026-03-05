class SSPPortal {

    static void registerStudent(String firstName, String lastName, String dob,
                                int age, long phoneNumber,
                                String email, String courseName,
                                String studentId) {

        System.out.println("SSP Scholarship Portal Account Created Successfully");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("DOB: " + dob);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("Course: " + courseName);
        System.out.println("Student ID: " + studentId);
    }
}