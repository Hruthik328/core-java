class CourseExecutor {

    public static void main(String[] args) {

        Course ref = new Course();

        boolean added = ref.addTechnology("Java");
        System.out.println(added);

        added = ref.addTechnology("Python");
        System.out.println(added);

        added = ref.addTechnology("C++");
        System.out.println(added);

        added = ref.addTechnology("JavaScript");
        System.out.println(added);

        added = ref.addTechnology("HTML");
        System.out.println(added);

        added = ref.addTechnology("CSS");
        System.out.println(added);

        added = ref.addTechnology("Spring Boot");
        System.out.println(added);

        added = ref.addTechnology("Hibernate");
        System.out.println(added);

        added = ref.addTechnology("React");
        System.out.println(added);

        added = ref.addTechnology("Angular");
        System.out.println(added);

        added = ref.addTechnology("Node.js");
        System.out.println(added);

        added = ref.addTechnology("MySQL");
        System.out.println(added);

        added = ref.addTechnology("MongoDB");
        System.out.println(added);

        added = ref.addTechnology("Docker");
        System.out.println(added);

        added = ref.addTechnology("Kubernetes");
        System.out.println(added);

        ref.getAddTechnologies();
    }
}