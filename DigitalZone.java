class DigitalZone {
    
	String laptopBrandNames[] = new String[6];
	int index;
	
	public boolean addLaptopBrands(String laptopBrandName){
	boolean isLaptopBrandAdded = false;
	if(index < laptopBrandNames.length){
	if(laptopBrandName != null && !laptopBrandName.isEmpty()){
	laptopBrandNames[index++] = laptopBrandName;
	isLaptopBrandAdded = true;
	
	}else System.out.println(laptopBrandName+"not valid");
	}
	else System.out.println("This is not available");
	return isLaptopBrandAdded;
	
	}
	
	public void getlaptopBrands(){
	for(String laptopBrandName : laptopBrandNames)
	System.out.println(laptopBrandName);
	}
}