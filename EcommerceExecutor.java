class EcommerceExecutor
{
	public static void main(String[] ee)
	{
		String product1Features[] = {"Lightweight","Waterproof"};
		String product2Features[] = {"Fast Charging","Long Battery"};
		String product3Features[] = {"HD Display","Slim Design"};
		String product4Features[] = {"Noise Cancellation","Wireless"};
		String product5Features[] = {"Eco Friendly","Durable"};

		Ecommerce ecommerce = new Ecommerce();

		Product product1 = new Product();
		product1.productId = 1;
		product1.productName = "mobile";
		product1.brand = "Motorola";
		product1.price = 20000;
		product1.category = "Electronics";
		product1.features = product1Features;

		System.out.println(ecommerce.createProduct(product1));

		Product product2 = new Product();
		product2.productId = 2;
		product2.productName = "Shoe";
		product2.brand = "Asian";
		product2.price = 1000;
		product2.category = "Footwear";
		product2.features = product2Features;

		System.out.println(ecommerce.createProduct(product2));

		Product product3 = new Product();
		product3.productId = 3;
		product3.productName = "Shirt";
		product3.brand = "Pan America";
		product3.price = 1200;
		product3.category = "men clothes";
		product3.features = product3Features;

		System.out.println(ecommerce.createProduct(product3));

		Product product4 = new Product();
		product4.productId = 4;
		product4.productName = "Headphones";
		product4.brand = "Sony";
		product4.price = 3000;
		product4.category = "Accessories";
		product4.features = product4Features;

		System.out.println(ecommerce.createProduct(product4));

		Product product5 = new Product();
		product5.productId = 5;
		product5.productName = "laptop";
		product5.brand = "dell";
		product5.price = 50000;
		product5.category = "Electronics";
		product5.features = product5Features;

		System.out.println(ecommerce.createProduct(product5));

		ecommerce.getAllProductDetails();
	}
}