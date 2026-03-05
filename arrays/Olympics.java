class Olympics {
	
	static String sportsNames[]= {"Swiming","Relay","wrestling","cycling","chase"};
	
	public static void getSportsName() {
		System.out.println("getsportsname invoked");
		
		for(String sportsName : sportsNames){
			System.out.println(sportsName);
		}
		System.out.println("getsportsname ended");
	
}
}