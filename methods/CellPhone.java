class CellPhone{
	
	static long contactNumbers[] = {9108343664l, 8296227580l, 9900972761l, 7411407073l, 7338651490l, 7975277980l, 6362149431l, 8762212829l, 9731862592l, 8296243664l, 8867101812l, 9482197018l, 9591024244l, 7338161024l, 9535272161l,6363358864l, 8762568336l, 8431691498l, 9481307111l, 9108673035l };
	
	
	public static void main(String [] args){
		/* long contactNumbers[] = {9108343664l, 8296227580l, 9900972761l, 7411407073l, 7338651490l, 7975277980l, 6362149431l, 8762212829l, 9731862592l, 8296243664l, 8867101812l, 9482197018l, 9591024244l, 7338161024l, 9535272161l,6363358864l, 8762568336l, 8431691498l, 9481307111l, 9108673035l };
		System.out.println("contact number list are:");
		
		System.out.println(contactNumbers[0] + " \n " + contactNumbers[0] + " \n " + contactNumbers[1] + " \n " + contactNumbers[2] + " \n " + contactNumbers[3] + " \n " + contactNumbers[4] + " \n " +
		contactNumbers[5] + " \n " + contactNumbers[6] + " \n " + contactNumbers[7] + " \n " + contactNumbers[8] + " \n " + contactNumbers[9] + " \n " + contactNumbers[11] + " \n " + contactNumbers[18] + " \n " +
		contactNumbers[12] + " \n " + contactNumbers[13] + " \n " + contactNumbers[13] + " \n " + contactNumbers[14] + " \n " + contactNumbers[15] + " \n " + contactNumbers[16] + " \n " + contactNumbers[17] + " \n " +
		contactNumbers[19] ); 
		
		long numberOne = contactNumbers[0];
        long numberTwo = contactNumbers[1];
        long numberThree = contactNumbers[2];
        long numberFour = contactNumbers[3];
        long numberFive = contactNumbers[4];
        long numberSix = contactNumbers[5];
        long numberSeven = contactNumbers[6];
        long numberEight = contactNumbers[7];
        long numberNine = contactNumbers[8];
        long numberTen = contactNumbers[9];
        long numberEleven = contactNumbers[10];
        long numberTwelve = contactNumbers[11];
        long numberThirteen = contactNumbers[12];
        long numberFourteen = contactNumbers[13];
        long numberFifteen = contactNumbers[14];
        long numberSixteen = contactNumbers[15];
        long numberSeventeen = contactNumbers[16];
        long numberEighteen = contactNumbers[17];
        long numberNineteen = contactNumbers[18];
        long numberTwenty = contactNumbers[19];

        // Print the contact numbers in the order from your original println
        System.out.println("Contact number list are:");
        System.out.println(numberOne + " \n" + numberOne + " \n" + numberTwo + " \n" + numberThree + " \n" + numberFour + " \n" + numberFive + " \n" +
                           numberSix + " \n" + numberSeven + " \n" + numberEight + " \n" + numberNine + " \n" + numberTen + " \n" + numberTwelve + " \n" + numberNineteen + " \n" +
                           numberThirteen + " \n" + numberFourteen + " \n" + numberFourteen + " \n" + numberFifteen + " \n" + numberSixteen + " \n" + numberSeventeen + " \n" + numberEighteen + " \n" +
                           numberTwenty); 
		
		long numberOne = 9108343664l ;
		long numberTwo  = 8296227580l;
		long numberThree = 9900972761l;
		long numberFour = 7411407073l;
		long numberFive = 7338651490l; 
		long numberSix = 7975277980l;
		long numberSeven = 6362149431l;
		long numberEight = 8762212829l; 
		long numberNine = 9731862592l; 
		long numberTen = 8296243664l; 
		long numberEleven = 8867101812l; 
		long numberTwelve = 9482197018l; 
		long numberThirteen = 9591024244l; 
		long numberFourteen = 7338161024l; 
		long numberFifteen = 9535272161l;
		long numberSixteen = 6363358864l; 
		long numberSeventeen = 8762568336l; 
		long numberEighteen = 8431691498l; 
		long numberNineteen = 9481307111l; 
		long numberTwenty = 9108673035l ;
		long contactNumbers [] = {numberOne,numberTwo, numberThree, numberFour, numberFive, numberSix, numberSeven, numberEight, numberNine, numberTen, numberEleven, numberTwelve, numberThirteen, numberFourteen, numberFifteen, numberSixteen, numberSeventeen, numberEighteen, numberNineteen, numberTwenty};  
		System.out.println("contact number list are:");
		for ( long contactNo : contactNumbers)
			System.out.println(contactNo);*/
	
    getcontactNumbers();	
	
	}
	
	static void getcontactNumbers(){
		for(long contactNumber : contactNumbers){
			System.out.println(contactNumber);
		}
	}
			
	
	
}