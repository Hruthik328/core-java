class CourseRunner {
    public static void main(String[] args) {

        Course c1 = new Course();
        c1.courseId = 1;
        c1.courseName = "Java";
        c1.duration = "3 Months";

        Course c2 = new Course();
        c2.courseId = 2;
        c2.courseName = "Python";
        c2.duration = "2 Months";

        Course c3 = new Course();
        c3.courseId = 3;
        c3.courseName = "Web Development";
        c3.duration = "4 Months";

        Course c4 = new Course();
        c4.courseId = 4;
        c4.courseName = "Data Science";
        c4.duration = "6 Months";

        Course c5 = new Course();
        c5.courseId = 5;
        c5.courseName = "Spring Boot";
        c5.duration = "3 Months";

        Course c6 = new Course();
        c6.courseId = 6;
        c6.courseName = "Machine Learning";
        c6.duration = "5 Months";

        Course c7 = new Course();
        c7.courseId = 7;
        c7.courseName = "Cloud Computing";
        c7.duration = "4 Months";

        Course c8 = new Course();
        c8.courseId = 8;
        c8.courseName = "Cyber Security";
        c8.duration = "3 Months";

        Course c9 = new Course();
        c9.courseId = 9;
        c9.courseName = "DevOps";
        c9.duration = "4 Months";

        Course c10 = new Course();
        c10.courseId = 10;
        c10.courseName = "AI";
        c10.duration = "6 Months";

        Course courses[] = new Course[10];

        courses[0] = c1;
        courses[1] = c2;
        courses[2] = c3;
        courses[3] = c4;
        courses[4] = c5;
        courses[5] = c6;
        courses[6] = c7;
        courses[7] = c8;
        courses[8] = c9;
        courses[9] = c10;

        for (Course c : courses) {
            System.out.println("ID: " + c.courseId);
            System.out.println("Course: " + c.courseName);
            System.out.println("Duration: " + c.duration);
            
        }
    }
}