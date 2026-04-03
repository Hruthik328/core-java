class Ibacco {

    String iceCreams[] = new String[10];
	int index;
	
	public boolean addIceCream(String iceCream) {
	   boolean isIceCreamAdded = false;
	
    if(index < iceCreams.legth) {	
	   if(iceCream != null && !iceCream.isEmpty()){
	   
	   iceCreams[index++] = iceCream;
	   
	   isIceCreamAdded = true;
	   
	   }
	   else System.out.println(iceCream + " is not valid");
	   
	}else System.out.println("Ibacco is the full of the iceCream, you contact later");
	   return isIceCreamAdded;
	   }
	   
	   public void getIceCream() {
	   
	   System.out.println("ice cream list are:");
	   for(String iceCream: iceCreams)
	       System.out.println(iceCream);
		   
		   }
}
	