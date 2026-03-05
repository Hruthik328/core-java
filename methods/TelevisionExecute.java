class TelevisionExecute{
	public static void main(String[] mob){
		String brand = Television.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Television.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Television.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}