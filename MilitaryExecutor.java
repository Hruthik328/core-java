class MilitaryExecutor {

    public static void main(String[] args) {

        Military ref = new Military();

        boolean added = ref.addWeapon("Rifle");
        System.out.println(added);

        added = ref.addWeapon("Pistol");
        System.out.println(added);

        added = ref.addWeapon("Machine Gun");
        System.out.println(added);

        added = ref.addWeapon("Sniper Rifle");
        System.out.println(added);

        added = ref.addWeapon("Grenade");
        System.out.println(added);

        added = ref.addWeapon("Rocket Launcher");
        System.out.println(added);

        added = ref.addWeapon("Missile");
        System.out.println(added);

        added = ref.addWeapon("Tank");
        System.out.println(added);

        added = ref.addWeapon("Fighter Jet");
        System.out.println(added);

        added = ref.addWeapon("Drone");
        System.out.println(added);

        added = ref.addWeapon("Submarine");
        System.out.println(added);

        added = ref.addWeapon("Warship");
        System.out.println(added);

        added = ref.addWeapon("Artillery");
        System.out.println(added);

        added = ref.addWeapon("Bazooka");
        System.out.println(added);

        added = ref.addWeapon("Mortar");
        System.out.println(added);

        added = ref.addWeapon("Helicopter");
        System.out.println(added);

        added = ref.addWeapon("Radar System");
        System.out.println(added);

        added = ref.addWeapon("Torpedo");
        System.out.println(added);

        added = ref.addWeapon("Mine");
        System.out.println(added);

        added = ref.addWeapon("Flamethrower");
        System.out.println(added);

        added = ref.addWeapon("Ballistic Missile");
        System.out.println(added);

        ref.getAddWeapons();
    }
}