class Country {
   
   String states[] = new String[29];
   int index;
   
   public boolean addState(String state){
    boolean isStatesAdded = false;
	if(index < states.legth){
	if(state != null && !state.isEmpty()) {
	
	   states[index++] = state;
	   
	   isStatesAdded = true;
	   } 
	   else System.out.println(state+"not in list");
	
	} 
	else System.out.println("This is the not the state ");
	   
	   return isStatesAdded;
    }	   
	public void getAddState(){
	for(String state : states)
	System.out.println(state);
	}
}
	