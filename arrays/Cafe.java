class Cafe {
	
	static String teanames[] = {"amrut Chaha", "elachi Chaha"  ,"Ginger chai","Green chai","Masala chai","Lemon chai"};
    static String coffeeNames[] = {"Espresso coffee","Doppio","Ristretto","Lungo","Cappuccino","Long black","Long black","French Press","Mocha","Cortado","Iced coffee","Vienna coffee"};
    static String snacks[] = {"Samosa","Vadapav","Kachori","Pakoda","Dhokla","Medhu vada","Paneer tikka","Momos","Bombay Sandwich","Veg Paneer Puff","Bun Butter"};
	
	

    public static void main(String[] args) {

        /*String cafeName = "Cringe cafe";
		String amrutChaha = "Amrut chai";
		String elachiChaha = "Elachi chai";
		String gingerChaha = "Ginger chai";
		String greenChaha = "Green chai";
		String masalaChaha = "Masala chai";
		String lemonChaha = "Lemon chai";
        String teanames[] = {amrutChaha, elachiChaha ,gingerChaha,greenChaha,masalaChaha,lemonChaha};
		
		String espressoCoffee = "Espresso coffee";
		String doppio = "Doppio";
		String ristretto = "Ristretto";
		String lungo = "Lungo";
		String cappuccino = "Cappuccino";
		String longBlack = "Long black";
		String americano = "Americano";
		String coffeeNames[] = {espressoCoffee,doppio,ristretto,lungo,cappuccino,longBlack,americano};
		
		String samosa = "Samosa";
		String vadapav = "Vadapav";
		String kachori = "Kachori";
		String pakoda = "Pakoda";
		String dhokla = "Dhokla";
		String medhuVada = "Medhu vada";
		String pannerTikka = " Panner tikka ";
		
		String snacks[] = {samosa,vadapav,kachori,pakoda,dhokla,medhuVada,pannerTikka};
		
		
		String teanames[] = {"amrut Chaha", "elachi Chaha"  ,"Ginger chai","Green chai","Masala chai","Lemon chai"};
        String coffeeNames[] = {"Espresso coffee","Doppio","Ristretto","Lungo","Cappuccino","Long black","Long black","French Press","Mocha","Cortado","Iced coffee","Vienna coffee"};
        String snacks[] = {"Samosa","Vadapav","Kachori","Pakoda","Dhokla","Medhu vada","Paneer tikka","Momos","Bombay Sandwich","Veg Paneer Puff","Bun Butter"};

        System.out.println("Cafe name is: " + cafeName);
		System.out.println("Tea lists:");
        System.out.println(teanames[0] + "\n" + teanames[1] + "\n" + teanames[2] + "\n" + teanames[3] + "\n" + teanames[4] + "\n" + teanames[5]);
		System.out.println("coffe lists:");
        System.out.println(coffeeNames[0] + "\n" + coffeeNames[1] + "\n" + coffeeNames[2] + "\n" + coffeeNames[3] + "\n" + coffeeNames[4] + "\n" + coffeeNames[5] + "\n" + coffeeNames[6] + "\n" + coffeeNames[7] + "\n" + coffeeNames[8] + "\n" + coffeeNames[9] + "\n" + coffeeNames[10] + "\n" + coffeeNames[11]);
		System.out.println("snacks lists:");
        System.out.println(snacks[0] + "\n" + snacks[1] + "\n" + snacks[2] + "\n" + snacks[3] + "\n" + snacks[4] + "\n" + snacks[5] + "\n" + snacks[6] + "\n" + snacks[7] + "\n" + snacks[8] + "\n" + snacks[9] + "\n" + snacks[10]); */
		
		/*String amruth  =  teaNames[0];
		System.out.println(amruth);
		
		String elachi =  teaNames[1];
		System.out.println(elachi);
		
		String ginger = teamNames[2];
		System.out.println(ginger);
		
		String green = teaNames[3];
		System.out.println(green);
		
		String masala = teaNames[4];
		syetem.out,println(masala);
		
		string lemon = teaNames[5];
		System.out.println(lemon);
		
		for(String teaName : teanames ) {
			
			System.out.println(teaName);
		
		
		}
		 for( String coffeeName : coffeeNames){
			 System.out.println(coffeeName);
			 
		 }
		 
		 for(String snack : snacks) {
			 System.out.println(snack);
		 }*/
			
    getTea();	
	
	getCoffee();
    	
	getSnacks();	
		
    }
	static void getTea(){
	for(String teaName : teanames ) {
			
			System.out.println(teaName);
		}
	}
	
	static void getCoffee(){
	for( String coffeeName : coffeeNames){
		    System.out.println(coffeeName);
			 
		}
    }
	static void getSnacks(){		
    for(String snack : snacks) {
		    System.out.println(snack);
		}
	}
}
