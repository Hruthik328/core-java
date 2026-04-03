class Amazon {

    String categoryNames[] = new String[21];
    int index;

    public boolean addCategory(String categoryName) {
        boolean isCategoryAdded = false;

        if (index < categoryNames.length) {
            if (categoryName != null && !categoryName.isEmpty()) {

                categoryNames[index++] = categoryName;
                isCategoryAdded = true;

            } else {
                System.out.println(categoryName + " is not valid");
            }
        } else {
            System.out.println("Category list is full");
        }

        return isCategoryAdded;
    }

    public void getAddCategories() {
        for (String categoryName : categoryNames)
            System.out.println(categoryName);
    }
}