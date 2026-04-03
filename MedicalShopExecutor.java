class MedicalShopExecutor {

    public static void main(String[] args) {

        MedicalShop ref = new MedicalShop();

        boolean added = ref.addMedicine("Paracetamol");
        System.out.println(added);

        added = ref.addMedicine("Ibuprofen");
        System.out.println(added);

        added = ref.addMedicine("Aspirin");
        System.out.println(added);

        added = ref.addMedicine("Amoxicillin");
        System.out.println(added);

        added = ref.addMedicine("Cetirizine");
        System.out.println(added);

        added = ref.addMedicine("Metformin");
        System.out.println(added);

        added = ref.addMedicine("Azithromycin");
        System.out.println(added);

        added = ref.addMedicine("Dolo 650");
        System.out.println(added);

        added = ref.addMedicine("ORS");
        System.out.println(added);

        added = ref.addMedicine("Insulin");
        System.out.println(added);

        ref.getAddMedicines();
    }
}