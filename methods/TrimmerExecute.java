class TrimmerExecute{
	public static void main(String[] mob){
		String brand = Trimmer.getBrand();
		System.out.println("the Brand name is"+brand);
		String color = Trimmer.getColour();
		System.out.println("The color of the brand is"+color);
		double price = Trimmer.getPrice();
		System.out.println("The price of the brand is"+price);
	}
}