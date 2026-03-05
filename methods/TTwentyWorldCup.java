class TTwentyWorldCup {
	static String groupA [] = { "India", "USA", "Pakisthan", "Netherland", "Namibia"};
    static String groupB [] = {"Srilanka", "Zimbabwe", "Ireland", "Australia", "Oman"};
    static String groupC [] = {"West Indies", "England", "Scotland", "Italy", "Nepal"};
	static String groupD [] = {"South Africa", "New Zealand", "Afghanistan", "UAE", "Canada"};
	public static void main(String [] args){
		/*String groupA [] = { "India", "USA", "Pakisthan", "Netherland", "Namibia"};
		String groupB [] = {"Srilanka", "Zimbabwe", "Ireland", "Australia", "Oman"};
		String groupC [] = {"West Indies", "England", "Scotland", "Italy", "Nepal"};
		String groupD [] = {"South Africa", "New Zealand", "Afghanistan", "UAE", "Canada"};
		
		System.out.println(" Group A lists :");
		System.out.println( groupA[0] + " \n " + groupA[1] + " \n " + groupA[2] + " \n " + groupA[3] + " \n "+ groupA[4]);
		System.out.println("Group B Lists:");
		System.out.println( groupB[0] + " \n " + groupB[1] + " \n " + groupB[2] + " \n " + groupB[3] + " \n " + groupB[4] );
		System.out.println("group c lists:");
		System.out.println( groupC[0] + "  \n " + groupC[1] + " \n " + groupC[2] + " \n "  + groupC[3] + " \n " + groupC[4] );
		System.out.println("group D lists:");
		System.out.println(groupD[0] + "  \n " + groupD[0] + " \n " + groupD[0] + " \n "   + groupD[0] + "  \n  " + groupD[0]); 
		
		
        String groupAOne = groupA[0];
        String groupATwo = groupA[1];
        String groupAThree = groupA[2];
        String groupAFour = groupA[3];
        String groupAFive = groupA[4];
        System.out.println("Group A lists:");
        System.out.println(groupAOne + " \n" + groupATwo + " \n" + groupAThree + " \n" + groupAFour + " \n" + groupAFive);

        
        String groupBOne = groupB[0];
        String groupBTwo = groupB[1];
        String groupBThree = groupB[2];
        String groupBFour = groupB[3];
        String groupBFive = groupB[4];
        System.out.println("Group B lists:");
        System.out.println(groupBOne + " \n" + groupBTwo + " \n" + groupBThree + " \n" + groupBFour + " \n" + groupBFive);

        
        String groupCOne = groupC[0];
        String groupCTwo = groupC[1];
        String groupCThree = groupC[2];
        String groupCFour = groupC[3];
        String groupCFive = groupC[4];
        System.out.println("Group C lists:");
        System.out.println(groupCOne + " \n" + groupCTwo + " \n" + groupCThree + " \n" + groupCFour + " \n" + groupCFive);

        
        String groupDOne = groupD[0];
        String groupDTwo = groupD[1];
        String groupDThree = groupD[2];
        String groupDFour = groupD[3];
        String groupDFive = groupD[4];
        System.out.println("Group D lists:");
        System.out.println(groupDOne + " \n" + groupDTwo + " \n" + groupDThree + " \n" + groupDFour + " \n" + groupDFive); 
		
		String groupAOne = "India";
        String groupATwo = "USA";
        String groupAThree = "Pakisthan";
        String groupAFour = "Netherland";
        String groupAFive = "Namibia";
        System.out.println("Group A lists:");
        String GroupsA[] = {groupAOne, groupATwo, groupAThree, groupAFour,groupAFive};
		
		
		for(String grpA : GroupsA)
			System.out.println(grpA);
		
		
		String groupBOne = "Srilanka";
        String groupBTwo = "Zimbabwe";
        String groupBThree = "Ireland";
        String groupBFour = "Austrelia";
        String groupBFive = "Oman";
        System.out.println("Group B lists:");
        String GroupsB[] = {groupBOne, groupBTwo, groupBThree, groupBFour,groupBFive};
		
		
		for(String grpB : GroupsB)
			System.out.println(grpB);
		
		
		String groupCOne = "west indies";
        String groupCTwo = "England";
        String groupCThree = "Scotland";
        String groupCFour = "Italy";
        String groupCFive = "Nepal";
        System.out.println("Group C lists:");
        String GroupsC[] = {groupCOne, groupCTwo, groupCThree, groupCFour,groupCFive};
		
		
		for(String grpC : GroupsC)
			System.out.println(grpC);
		
		
		String groupDOne = "South Africa";
        String groupDTwo = "New Zealand";
        String groupDThree = "Afghanistan";
        String groupDFour = "UAE";
        String groupDFive = "Canada";
        System.out.println("Group D lists:");
        String GroupsD[] = {groupDOne, groupDTwo, groupDThree, groupDFour,groupDFive};
		
		
		for(String grpD : GroupsD)
			System.out.println(grpD);*/
		
		getGroupA();
		
		getGroupB();
		
		getGroupC();
		
		getGroupD();
		
    }
	
	static void getGroupA(){
		for(String grpA : groupA){
			System.out.println(grpA);
		}
	}
	
	static void getGroupB(){
		for(String grpB : groupB) {
			System.out.println(grpB);
		}
	}
	static void getGroupC(){
		for(String grpC : groupC) {
			System.out.println(grpC);
		}
	}
	static void getGroupD(){
		for(String grpD : groupD) {
			System.out.println(grpD);
		}
	}
}

