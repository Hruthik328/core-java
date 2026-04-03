class Hungama {

    String showNames[] = new String[14];
    int index;

    public boolean addShow(String showName) {
        boolean isShowAdded = false;

        if (index < showNames.length) {
            if (showName != null && !showName.isEmpty()) {

                showNames[index++] = showName;
                isShowAdded = true;

            } else {
                System.out.println(showName + " is not valid");
            }
        } else {
            System.out.println("Show list is full");
        }

        return isShowAdded;
    }

    public void getAddShows() {
        for (String showName : showNames)
            System.out.println(showName);
    }
}