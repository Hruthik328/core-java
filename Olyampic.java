class Olyampic {
   
   String sportsNames[] = new String[11];
   int index;
   
   public boolean addSports(String sportsName ){
    boolean isSportsAdded = false;
	if(index < sportsNames.length){
	if(sportsName != null && !sportsName.isEmpty()) {
	
	   sportsNames[index++] = sportsName;
	   
	   isSportsAdded = true;
	   } 
	   else System.out.println(sportsName+"not in list");
	
	} 
	else System.out.println("This is the not the sportsName ");
	   
	   return isSportsAdded;
    }	   
	public void getAddSports(){
	for(String sportsName : sportsNames)
	System.out.println(sportsName);
	}
}