class wallRunner {
public static void main(String [] args){
   
   String wallName;
	String wallColor;
   
   Wall wallOne = new Wall ();
   wallOne.wallId =1;
   wallOne.wallName = "Panelling Design";
   wallOne.wallColor = "yellow";

   Wall wallTwo = new Wall();
   wallTwo.wallId =2;
   wallTwo.wallName ="plane" ;
   wallTwo.wallColor = "yellow";
   
   Wall wallThree = new Wall();
   wallThree.wallId =2;
   wallThree.wallName ="plane" ;
   wallThree.wallColor = "Orange";
   
   Wall wallFour = new Wall();
   wallFour.wallId =2;
   wallFour.wallName ="Bricks" ;
   wallFour.wallColor = "Red";
   
   Wall wallFive = new Wall();
   wallFive.wallId =2;
   wallFive.wallName ="Rough wall" ;
   wallFive.wallColor = "Reverse of Sea";
   
   Wall wallSix = new Wall();
   wallSix.wallId =2;
   wallSix.wallName ="plane" ;
   wallSix.wallColor = "Blue";
   
   Wall wallSeven = new Wall();
   wallSeven.wallId =2;
   wallSeven.wallName ="Stones" ;
   wallSeven.wallColor = "Black";
   
   Wall wallEight = new Wall();
   wallEight.wallId =2;
   wallEight.wallName ="Smooth wall" ;
   wallEight.wallColor = "Orange";
   
   Wall wallNine = new Wall();
   wallNine.wallId =2;
   wallNine.wallName ="white stone" ;
   wallNine.wallColor = "white";
   
   Wall wallTen = new Wall();
   wallTen.wallId =2;
   wallTen.wallName ="plane" ;
   wallTen.wallColor = "yellow";


   Wall walls[] = new Wall[10];
   walls[0] = wallOne;
   walls[1]= wallTwo;
   walls[2] = wallThree;
   walls[3] = wallFour;
   walls[4] = wallFive;
   walls[5] = wallSix;
   walls[6] = wallSeven;
   walls[7] = wallEight;
   walls[8] = wallNine;
   walls[9] = wallTen;


  for(Wall wall : walls) {
  System.out.println(wall.wallId);
  System.out.println(wall.wallName);
  System.out.println(wall.wallColor);
}
}
}