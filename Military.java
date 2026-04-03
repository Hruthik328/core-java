class Military {

    String weapons[] = new String[21];
    int index;

    public boolean addWeapon(String weapon) {
        boolean isWeaponAdded = false;

        if (index < weapons.length) {
            if (weapon != null && !weapon.isEmpty()) {

                weapons[index++] = weapon;
                isWeaponAdded = true;

            } else {
                System.out.println(weapon + " is not valid");
            }
        } else {
            System.out.println("Weapons list is full");
        }

        return isWeaponAdded;
    }

    public void getAddWeapons() {
        for (String weapon : weapons)
            System.out.println(weapon);
    }
}