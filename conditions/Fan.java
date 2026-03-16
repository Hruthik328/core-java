class Fan{
	static boolean switchOf;
	static int maxSpeed=4;
	static int minSpeed=0;
	static int currentSpeed=1;
	
	static void IncreaseSpeed(){
		if(switchOf){
			System.out.println("Fan is off");
		}else{
			if(currentSpeed<maxSpeed){
				currentSpeed=currentSpeed+1;
				System.out.println("current speed is: "+currentSpeed);
			}else{
				System.out.println("Reached maximum speed");
			}
		}
	}
	
	static void DecreaseVolume(){
		if(switchOf){
			System.out.println("Fan is off");
		}else{
			if(currentSpeed>minSpeed){
				currentSpeed=currentSpeed-1;
				System.out.println("current speed is: "+currentSpeed);
			}else{
				System.out.println("Reached minimum limit");
			}
		}
	}
	
}