class IndianTestTeamExecutor {

    public static void main(String[] args) {

        IndianTestTeam ref = new IndianTestTeam();

        boolean added = ref.addPlayer("Rohit Sharma");
        System.out.println(added);

        added = ref.addPlayer("Shubman Gill");
        System.out.println(added);

        added = ref.addPlayer("Virat Kohli");
        System.out.println(added);

        added = ref.addPlayer("Ajinkya Rahane");
        System.out.println(added);

        added = ref.addPlayer("KL Rahul");
        System.out.println(added);

        added = ref.addPlayer("Rishabh Pant");
        System.out.println(added);

        added = ref.addPlayer("Ravindra Jadeja");
        System.out.println(added);

        added = ref.addPlayer("Ravichandran Ashwin");
        System.out.println(added);

        added = ref.addPlayer("Jasprit Bumrah");
        System.out.println(added);

        added = ref.addPlayer("Mohammed Shami");
        System.out.println(added);

        added = ref.addPlayer("Mohammed Siraj");
        System.out.println(added);

        ref.getAddPlayers();
    }
}