class DigitalZoneExecutor {
     
	 
	public static void main(String [] args) {
	
	DigitalZone DZone = new DigitalZone();
    boolean added = DZone.addLaptopBrands("HP");
	System.out.println(added);
	added = DZone.addLaptopBrands( "Lenovo");
	System.out.println(added);
	added = DZone.addLaptopBrands("Dell");
	System.out.println(added);
	added = DZone.addLaptopBrands("Apple");
	System.out.println(added);
	added = DZone.addLaptopBrands("Asus");
	System.out.println(added);
	added = DZone.addLaptopBrands("Acer");
	System.out.println(added);
	DZone.getlaptopBrands();
	}
}