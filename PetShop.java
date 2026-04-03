class PetShop {

    String accessories[] = new String[16];
    int index;

    public boolean addAccessory(String accessory) {
        boolean isAccessoryAdded = false;

        if (index < accessories.length) {
            if (accessory != null && !accessory.isEmpty()) {

                accessories[index++] = accessory;
                isAccessoryAdded = true;

            } else {
                System.out.println(accessory + " is not valid");
            }
        } else {
            System.out.println("Accessories list is full");
        }

        return isAccessoryAdded;
    }

    public void getAddAccessories() {
        for (String accessory : accessories)
            System.out.println(accessory);
    }
}