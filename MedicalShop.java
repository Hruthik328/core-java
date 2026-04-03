class MedicalShop {

    String medicineNames[] = new String[10];
    int index;

    public boolean addMedicine(String medicineName) {
        boolean isMedicineAdded = false;

        if (index < medicineNames.length) {
            if (medicineName != null && !medicineName.isEmpty()) {

                medicineNames[index++] = medicineName;
                isMedicineAdded = true;

            } else {
                System.out.println(medicineName + " is not valid");
            }
        } else {
            System.out.println("Medicine list is full");
        }

        return isMedicineAdded;
    }

    public void getAddMedicines() {
        for (String medicineName : medicineNames)
            System.out.println(medicineName);
    }
}