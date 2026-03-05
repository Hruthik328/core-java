class HeadSetExecutor {
	public static void main(String [] product) {
		System.out.println("main started");
			 String brand = Headset.getBrand();
	    System.out.println("the head set brand is " +brand);
		 
	
		System.out.println("The head set price is :" + Headset.getPrice());
		
		String color = Headset.getColor();
		System.out.println("The head set color is :" + color);
		
		
		System.out.println("main ended");
		
		return ;
	}
}
