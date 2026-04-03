class IbaccoExecutor {
    
	 public static void main(String [] args) {
	 
	 
	 Ibacco ib = new Ibacco();
	 
	 boolean added = ib.addIceCream("venilla");
	 System.out.println(added);
	 added = ib.addIceCream("ButterScotch");
	 System.out.println(added);
	 added = ib.addIceCream("Rabdi");
	 System.out.println(added);
	 added = ib.addIceCream("Chocolate");
	 System.out.println(added);
	 added = ib.addIceCream("Pista");
	 System.out.println(added);
	 added = ib.addIceCream("Blue Berry");
	 System.out.println(added);
	 added = ib.addIceCream("Mango");
	 System.out.println(added);
	 added = ib.addIceCream("Faluda");
	 System.out.println(added);
	 added = ib.addIceCream("Black Current");
	 System.out.println(added);
	 added = ib.addIceCream("strawberry");
	 System.out.println(added);
	 
	 ib.getIceCream();
	 }
}