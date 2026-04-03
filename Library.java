class Library {

    String bookNames[] = new String[13];
    int index;

    public boolean addBook(String bookName) {
        boolean isBookAdded = false;

        if (index < bookNames.length) {
            if (bookName != null && !bookName.isEmpty()) {

                bookNames[index++] = bookName;
                isBookAdded = true;

            } else {
                System.out.println(bookName + " is not valid");
            }
        } else {
            System.out.println("Book list is full");
        }

        return isBookAdded;
    }

    public void getAddBooks() {
        for (String bookName : bookNames)
            System.out.println(bookName);
    }
}