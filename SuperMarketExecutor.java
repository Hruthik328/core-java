class SuperMarketExecutor {
     
	 
	public static void main(String [] args) {
	
	SuperMarket Market = new SuperMarket();
    boolean added = Market.addProduct("noodles");
	System.out.println(added);
	added = Market.addProduct( "Rice");
	System.out.println(added);
	added = Market.addProduct("Corn");
	System.out.println(added);
	added = Market.addProduct("Apple");
	System.out.println(added);
	added = Market.addProduct("Seven up");
	System.out.println(added);
	added = Market.addProduct("lays");
	System.out.println(added);
	Market.getproductNames();
	}
}