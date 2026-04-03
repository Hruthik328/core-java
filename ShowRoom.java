 class ShowRoom {

    String managers[] = new String[8];
    int index;

    public boolean addManager(String managerName) {
        boolean isManagerAdded = false;

        if (index < managers.length) {
            if (managerName != null && !managerName.isEmpty()) {

                managers[index++] = managerName;
                isManagerAdded = true;

            } else {
                System.out.println(managerName + " is not valid");
            }
        } else {
            System.out.println("Managers list is full");
        }

        return isManagerAdded;
    }

    public void getAddManagers() {
        for (String managerName : managers)
            System.out.println(managerName);
    }
}