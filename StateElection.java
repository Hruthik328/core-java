class StateElection {

    String partyNames[] = new String[7];
    int index;

    public boolean addParty(String partyName) {
        boolean isPartyAdded = false;

        if (index < partyNames.length) {
            if (partyName != null && !partyName.isEmpty()) {

                partyNames[index++] = partyName;
                isPartyAdded = true;

            } else {
                System.out.println(partyName + " is not valid");
            }
        } else {
            System.out.println("Party list is full");
        }

        return isPartyAdded;
    }

    public void getAddParties() {
        for (String partyName : partyNames)
            System.out.println(partyName);
    }
}