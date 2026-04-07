class Cylinder {
    String CylinderNames[] = new String[15];
    int index;

    public boolean addCylinder(String cylinderName) {
        boolean isCylinderAdded = false;
        if (cylinderName != null && !cylinderName.isEmpty()) {
            CylinderNames[index++] = cylinderName;
            isCylinderAdded = true;
        } else {
            System.out.println("cylinder not added");
        }
        return isCylinderAdded;
    }

    public boolean updateCylinder(String oldName, String newName) {
        boolean isUpdated = false;
         for (int i = 0; i < CylinderNames.length; i++) {
          if (CylinderNames[i] != null && CylinderNames[i]==oldName) {
                    CylinderNames[i] = newName;
             isUpdated = true;
                    break;
                }
            }
     if (isUpdated == false) {
            System.out.println("cylinder not found for update");
        }

        return isUpdated;
    }

    public boolean deleteCylinder(String cylinderName) {
    boolean isDeleted = false;
         for (int i = 0; i < CylinderNames.length; i++) {
        if (CylinderNames[i] != null && CylinderNames[i]==cylinderName) {
            CylinderNames[i] = null;
             isDeleted = true;
                    break;
                }
            }
        if (isDeleted == false) {
            System.out.println("Cylinder not found for delete");
        }
        return isDeleted;
    }
    public void getCylinder() {
        System.out.println("the cylinder names are :");
        for (String cylinderName : CylinderNames) {
            System.out.println(cylinderName);
        }
    }
}