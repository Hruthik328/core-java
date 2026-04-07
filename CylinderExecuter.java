class CylinderExecuter {
    public static void main(String args[]) {
    Cylinder y = new Cylinder();

        boolean added = y.addCylinder("HP");
        System.out.println(added);
        added = y.addCylinder("Bharat");
        System.out.println(added);
        added = y.addCylinder("Indane gas");
        System.out.println(added);
        added = y.addCylinder("Reliance gas");
        System.out.println(added);
        added = y.addCylinder("Go Gas");
        System.out.println(added);
        added = y.addCylinder("Shiv gas");
        System.out.println(added);
        added = y.addCylinder("steel gas");
        System.out.println(added);
        added = y.addCylinder("Composite cylinder");
        System.out.println(added);
        added = y.addCylinder("chhotu cylinder");
        System.out.println(added);
        added = y.addCylinder("Everest kanto");
        System.out.println(added);
        added = y.addCylinder("Mauri udyog");
        System.out.println(added);
        added = y.addCylinder("Rajasthan cylinder");
        System.out.println(added);
        
	
	boolean updated = y.updateCylinder("HP", "Hindusthan Petrolium");
        System.out.println("Updated: " + updated);

        boolean deleted = y.deleteCylinder("Mauri udyog");
    System.out.println("Deleted: " + deleted);

        y.getCylinder();
    }
}