class Course {

    String technologies[] = new String[15];
    int index;

    public boolean addTechnology(String technology) {
        boolean isTechnologyAdded = false;

        if (index < technologies.length) {
            if (technology != null && !technology.isEmpty()) {

                technologies[index++] = technology;
                isTechnologyAdded = true;

            } else {
                System.out.println(technology + " is not valid");
            }
        } else {
            System.out.println("Technologies list is full");
        }

        return isTechnologyAdded;
    }

    public void getAddTechnologies() {
        for (String technology : technologies)
            System.out.println(technology);
    }
}