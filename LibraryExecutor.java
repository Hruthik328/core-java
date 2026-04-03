class LibraryExecutor {

    public static void main(String[] args) {

        Library ref = new Library();

        boolean added = ref.addBook("Java");
        System.out.println(added);

        added = ref.addBook("Python");
        System.out.println(added);

        added = ref.addBook("C Programming");
        System.out.println(added);

        added = ref.addBook("Data Structures");
        System.out.println(added);

        added = ref.addBook("Algorithms");
        System.out.println(added);

        added = ref.addBook("Operating System");
        System.out.println(added);

        added = ref.addBook("DBMS");
        System.out.println(added);

        added = ref.addBook("Computer Networks");
        System.out.println(added);

        added = ref.addBook("Software Engineering");
        System.out.println(added);

        added = ref.addBook("AI");
        System.out.println(added);

        added = ref.addBook("Machine Learning");
        System.out.println(added);

        added = ref.addBook("Cloud Computing");
        System.out.println(added);

        added = ref.addBook("Cyber Security");
        System.out.println(added);

        ref.getAddBooks();
    }
}