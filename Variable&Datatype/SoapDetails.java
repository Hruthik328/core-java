class SoapDetails {
   
       
  
    static String productName = "Lux";
    static String manufacturer = "Indian soap";
    static String itemModelNumber = "768590858";
    static String asin = "R00GHR071X";
    static String productDimensions = "25.5 x 7.5 x 5.5 cm";
    
	
	public static void main(String[] details){
		
	 String productName = "Mysore Sandal Soap (Pack of 3)";
     String manufacturer = "Karnataka Soaps and Detergents Ltd";
     String itemModelNumber = "8901287100518";
     String asin = "B00BMR071W";
     String productDimensions = "22.5 x 6.5 x 4.5 cm";
    
    System.out.println("Mysore sandal soap details");	
    System.out.println("The product name is: " + productName);
    System.out.println("The manufacturer is: " + manufacturer);
    System.out.println("The item model number is: " + itemModelNumber);
    System.out.println("The ASIN number is: " + asin);
    System.out.println("The product dimensions are: " + productDimensions);
	System.out.println("LUX soap details");
	System.out.println("The product name is: " + SoapDetails.productName);
    System.out.println("The manufacturer is: " + SoapDetails.manufacturer);
    System.out.println("The item model number is: " + SoapDetails.itemModelNumber);
    System.out.println("The ASIN number is: " + SoapDetails.asin);
    System.out.println("The product dimensions are: " + SoapDetails.productDimensions);
	

    
    
   }   
}
