class SuperMarket {
    
	String productNames[] = new String[8];
	int index;
	
	public boolean addProduct(String productName){
	boolean isProductNamesAdded = false;
	if(index < productNames.length){
	if(productName != null && !productName.isEmpty()){
	productNames[index++] = productName;
	isProductNamesAdded = true;
	
	}else System.out.println(productName+"not valid");
	}
	else System.out.println("This is not available");
	return isProductNamesAdded;
	
	}
	
	public void getproductNames(){
	for(String productName : productNames)
	System.out.println(productName);
	}
}