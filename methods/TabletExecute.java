class TabletExecute{
	public static void main(String[] mob){
		String brand = Tablet.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Tablet.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Tablet.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}