class BookRunner {
    public static void main(String[] args) {

        Book b1 = new Book();
        b1.bookId = 1;
        b1.title = "Java Basics";
        b1.author = "James";

        Book b2 = new Book();
        b2.bookId = 2;
        b2.title = "Python Guide";
        b2.author = "Guido";

        Book b3 = new Book();
        b3.bookId = 3;
        b3.title = "C Programming";
        b3.author = "Dennis";

        Book b4 = new Book();
        b4.bookId = 4;
        b4.title = "Data Structures";
        b4.author = "Mark";

        Book b5 = new Book();
        b5.bookId = 5;
        b5.title = "Algorithms";
        b5.author = "Robert";

        Book b6 = new Book();
        b6.bookId = 6;
        b6.title = "Operating System";
        b6.author = "Andrew";

        Book b7 = new Book();
        b7.bookId = 7;
        b7.title = "Database Systems";
        b7.author = "Elmasri";

        Book b8 = new Book();
        b8.bookId = 8;
        b8.title = "Computer Networks";
        b8.author = "Tanenbaum";

        Book b9 = new Book();
        b9.bookId = 9;
        b9.title = "Spring Boot";
        b9.author = "Rod";

        Book b10 = new Book();
        b10.bookId = 10;
        b10.title = "Microservices";
        b10.author = "Sam";

        Book books[] = new Book[10];

        books[0] = b1;
        books[1] = b2;
        books[2] = b3;
        books[3] = b4;
        books[4] = b5;
        books[5] = b6;
        books[6] = b7;
        books[7] = b8;
        books[8] = b9;
        books[9] = b10;

        for (Book b : books) {
            System.out.println("ID: " + b.bookId);
            System.out.println("Title: " + b.title);
            System.out.println("Author: " + b.author);
        }
    }
}