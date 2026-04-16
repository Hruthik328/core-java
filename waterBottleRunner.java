class waterBottleRunner {
   public static void main(String [] args){
   
   WaterBottle waterOne = new WaterBottle ();
   waterOne.waterBottleId =1;
   waterOne.waterBottleName = "Bisleri";
   waterOne.ltrs = "1 ltrs";

   WaterBottle waterTwo = new WaterBottle();
   waterTwo.waterBottleId =2;
   waterTwo.waterBottleName ="bailley" ;
   waterTwo.ltrs = "1 ltrs";
   
   WaterBottle waterThree = new WaterBottle();
   waterThree.waterBottleId =3;
   waterThree.waterBottleName ="Kinley" ;
   waterThree.ltrs = "1 ltrs";
   
   WaterBottle waterFour = new WaterBottle();
   waterFour.waterBottleId =4;
   waterFour.waterBottleName ="Aqua fine" ;
   waterFour.ltrs = "1 ltrs";
   
   WaterBottle waterFive = new WaterBottle();
   waterFive.waterBottleId =5;
   waterFive.waterBottleName ="kingfisher" ;
   waterFive.ltrs = "1 ltrs";
   
   WaterBottle waterSix = new WaterBottle();
   waterSix.waterBottleId =6;
   waterSix.waterBottleName ="Tata copper" ;
   waterSix.ltrs = "1 ltrs";
   
   WaterBottle waterSeven = new WaterBottle();
   waterSeven.waterBottleId =7;
   waterSeven.waterBottleName ="Clear pani" ;
   waterSeven.ltrs = "1 ltrs";
   
   WaterBottle waterEight = new WaterBottle();
   waterEight.waterBottleId =8;
   waterEight.waterBottleName ="Independence" ;
   waterEight.ltrs = "1 ltrs";
   
   WaterBottle waterNine = new WaterBottle();
   waterNine.waterBottleId =9;
   waterNine.waterBottleName ="Qua" ;
   waterNine.ltrs = "1 ltrs";
   
   WaterBottle waterTen = new WaterBottle();
   waterTen.waterBottleId =10;
   waterTen.waterBottleName ="Bindu" ;
   waterTen.ltrs = "1 ltrs";


   WaterBottle WaterBottles[] = new WaterBottle[10];
   WaterBottles[0] = waterOne;
   WaterBottles[1]= waterTwo;
   WaterBottles[2] = waterThree;
   WaterBottles[3] = waterFour;
   WaterBottles[4] = waterFive;
   WaterBottles[5] = waterSix;
   WaterBottles[6] = waterSeven;
   WaterBottles[7] = waterEight;
   WaterBottles[8] = waterNine;
   WaterBottles[9] = waterTen;


  for(WaterBottle waterBottle : WaterBottles) {
  System.out.println(waterBottle.waterBottleId);
  System.out.println(waterBottle.waterBottleName);
  System.out.println(waterBottle.ltrs);
}
}
}