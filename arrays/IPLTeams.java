class IPLTeams {
	static String IPLTeamsNames [] = { "Mumbai Indians", "Royal challengers Bengaluru", "Chennai super kings", "Gujarath titans", "Sunrisers Hyderabad", "Delhi capitals", "kolkata knight riders", "lucknow super giants", "Punjab Kings", "Rajasthan royals"};
	public static void main (String[] args){
		/*String IPLTeamsNames [] = { "Mumbai Indians", "Royal challengers Bengaluru", "Chennai super kings", "Gujarath titans", "Sunrisers Hyderabad", "Delhi capitals", "kolkata knight riders", "lucknow super giants", "Punjab Kings", "Rajasthan royals"};
		 
		 System.out.println(" IPL teams are:");
	    System.out.println(IPLTeamsNames[0] + " \n " + IPLTeamsNames[1] + " \n " + IPLTeamsNames[2] + " \n " + IPLTeamsNames[3] + " \n " + IPLTeamsNames[4] + " \n " + IPLTeamsNames[5] + " \n " + IPLTeamsNames[6] + " \n " + IPLTeamsNames[7] + " \n " + IPLTeamsNames[8] + " \n " + IPLTeamsNames[9] ); 
		
		String IPLTeamOne = IPLTeamsNames[0];
		String IPLTeamTwo = IPLTeamsNames[1];
		String IPLTeamThree = IPLTeamsNames[2];
		String IPLTeamFour = IPLTeamsNames[3];
		String IPLTeamFive = IPLTeamsNames[4];
		String IPLTeamSix = IPLTeamsNames[5];
		String IPLTeamSeven = IPLTeamsNames[6];
		String IPLTeamEight = IPLTeamsNames[7];
		String IPLTeamNine = IPLTeamsNames[8];
		String IPLTeamTen = IPLTeamsNames[9];
		
		System.out.println(IPLTeamOne + "\n "+ IPLTeamTwo + "\n "+ IPLTeamThree + "\n "+ IPLTeamFour + "\n "+ IPLTeamFive + "\n "+  IPLTeamSix + "\n "+  IPLTeamSeven + "\n "+  IPLTeamEight + "\n "+ IPLTeamNine + "\n "+ IPLTeamTen ); 
		
		String IPLTeamOne = "Mumbai Indians";
		String IPLTeamTwo = "Royal challengers Bengaluru";
		String IPLTeamThree = "Chennai super kings";
		String IPLTeamFour = "Gujarath titans";
		String IPLTeamFive = "Sunrisers Hyderabad";
		String IPLTeamSix = "Delhi capitals" ;
		String IPLTeamSeven = "kolkata knight riders" ;
		String IPLTeamEight = "lucknow super giants" ;
		String IPLTeamNine = "Punjab Kings" ;
		String IPLTeamTen = "Rajasthan royals";
		
		String IPLTeamsNames [] = {IPLTeamOne ,IPLTeamTwo , IPLTeamThree , IPLTeamFour  ,IPLTeamFive , IPLTeamSix , IPLTeamSeven , IPLTeamEight, IPLTeamNine, IPLTeamTen };
		System.out.println(" IPL teams are:");
		for(String IPLTeam : IPLTeamsNames)
			System.out.println(IPLTeam);*/
		 
		
		getIPLTeams();
		
	}
	static void getIPLTeams(){
		for(String IPLTeamName : IPLTeamsNames){
			System.out.println(IPLTeamName);
		}
	}
	
}