class ShowRoomExecutor {

    public static void main(String[] args) {

        ShowRoom ref = new ShowRoom();

        boolean added = ref.addManager("Ravi");
        System.out.println(added);

        added = ref.addManager("Suresh");
        System.out.println(added);

        added = ref.addManager("Mahesh");
        System.out.println(added);

        added = ref.addManager("Ramesh");
        System.out.println(added);

        added = ref.addManager("Kiran");
        System.out.println(added);

        added = ref.addManager("Arjun");
        System.out.println(added);

        added = ref.addManager("Vikram");
        System.out.println(added);

        added = ref.addManager("Rahul");
        System.out.println(added);

        ref.getAddManagers();
    }
}