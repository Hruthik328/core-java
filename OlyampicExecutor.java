class OlyampicExecutor {
     
	 
	public static void main(String [] args) {
	
	Olyampic Omc = new Olyampic();
    boolean added = Omc.addSports("Archery");
	System.out.println(added);
	added = Omc.addSports( "Swimming");
	System.out.println(added);
	added = Omc.addSports("Diving");
	System.out.println(added);
	added = Omc.addSports("Water Polo");
	System.out.println(added);
	added = Omc.addSports("Artistic Swimming");
	System.out.println(added);
	added = Omc.addSports("Track & Field");
	System.out.println(added);
	added = Omc.addSports("Marathon");
	System.out.println(added);
	added = Omc.addSports("Race Walk");
	System.out.println(added);
	added = Omc.addSports("Badminton");
	System.out.println(added);
	added = Omc.addSports("Boxing");
	System.out.println(added);
	added = Omc.addSports("Jumping");
	System.out.println(added);
	
	Omc.getAddSports();
	}
}