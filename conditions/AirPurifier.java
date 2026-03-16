class AirPurifier{
	static boolean isOn=true;
	static int maxLevel=8;
	static int minLevel=0;
	static int currentLevel=3;

	static void increaseLevel(){
		if(isOn){
			if(currentLevel<maxLevel){
				currentLevel++;
				System.out.println("Purification level increased to: "+currentLevel);
			}else{
				System.out.println("Reached maximum level");
			}
		}
	}

	static void decreaseLevel(){
		if(isOn){
			if(currentLevel>minLevel){
				currentLevel--;
				System.out.println("Purification level decreased to: "+currentLevel);
			}else{
				System.out.println("Reached minimum level");
			}
		}
	}
}