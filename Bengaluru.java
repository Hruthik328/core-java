class Bengaluru {

   int pinCodes[] = new int[5];
   int index;
   
   public boolean addPinCode(int pinCode){
   System.out.println("invoked addPinCodes");
   boolean isPinCodeAdded = false;
   
   if(pinCode != 0 && pinCode > 0){
   
   pinCodes[index++] = pinCode;
   
   isPinCodeAdded = true;
   }
   else System.out.println(pinCode + "is not valid");
   
   return isPinCodeAdded;
   
   }
   
   public void getPinCodes(){
   
   for(int pinCode : pinCodes) {
   
   System.out.println(pinCode);
   }
}
}