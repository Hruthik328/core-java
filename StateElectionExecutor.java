class StateElectionExecutor {

    public static void main(String[] args) {

        StateElection ref = new StateElection();

        boolean added = ref.addParty("BJP");
        System.out.println(added);

        added = ref.addParty("INC");
        System.out.println(added);

        added = ref.addParty("AAP");
        System.out.println(added);

        added = ref.addParty("JDS");
        System.out.println(added);

        added = ref.addParty("Shiv Sena");
        System.out.println(added);

        added = ref.addParty("TMC");
        System.out.println(added);

        added = ref.addParty("DMK");
        System.out.println(added);

        ref.getAddParties();
    }
}