class HospitalRunner {
    public static void main(String[] args) {

        Patient p1 = new Patient();
        p1.patientId = 1;
        p1.name = "Rahul";
        p1.disease = "Fever";

        Patient p2 = new Patient();
        p2.patientId = 2;
        p2.name = "Anu";
        p2.disease = "Cold";

        Patient p3 = new Patient();
        p3.patientId = 3;
        p3.name = "Ravi";
        p3.disease = "Headache";

        Patient p4 = new Patient();
        p4.patientId = 4;
        p4.name = "Sneha";
        p4.disease = "Cough";

        Patient p5 = new Patient();
        p5.patientId = 5;
        p5.name = "Kiran";
        p5.disease = "Allergy";

        Patient p6 = new Patient();
        p6.patientId = 6;
        p6.name = "Meena";
        p6.disease = "Fever";

        Patient p7 = new Patient();
        p7.patientId = 7;
        p7.name = "Arjun";
        p7.disease = "Infection";

        Patient p8 = new Patient();
        p8.patientId = 8;
        p8.name = "Pooja";
        p8.disease = "Flu";

        Patient p9 = new Patient();
        p9.patientId = 9;
        p9.name = "Vikram";
        p9.disease = "Asthma";

        Patient p10 = new Patient();
        p10.patientId = 10;
        p10.name = "Divya";
        p10.disease = "Diabetes";

        Patient patients[] = new Patient[10];

        patients[0] = p1;
        patients[1] = p2;
        patients[2] = p3;
        patients[3] = p4;
        patients[4] = p5;
        patients[5] = p6;
        patients[6] = p7;
        patients[7] = p8;
        patients[8] = p9;
        patients[9] = p10;

        for (Patient p : patients) {
            System.out.println("ID: " + p.patientId);
            System.out.println("Name: " + p.name);
            System.out.println("Disease: " + p.disease);
            
        }
    }
}