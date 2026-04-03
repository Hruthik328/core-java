class BengaluruExecutor {

 public static void main(String [] args) {
 
 Bengaluru ben = new Bengaluru();
 
 boolean added = ben.addPinCode(577201);
 System.out.println(added);
 
 added = ben.addPinCode(577202);
 System.out.println(added);
 
 added = ben.addPinCode(577203);
 System.out.println(added);
 
 added = ben.addPinCode(577204);
 System.out.println(added);
 
 ben.getPinCodes();
 }
 }