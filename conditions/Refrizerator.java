class Refrizerator{
	static boolean switchOf;
	static int maxCold=5;
	static int minCold=0;
	static int currentTemperature=1;
	
	static void IncreaseCold(){
		if(switchOf){
			System.out.println("Refrizerator is off");
		}else{
			if(currentTemperature<maxCold){
				currentTemperature=currentTemperature+1;
				System.out.println("current temp is: "+currentTemperature);
			}else{
				System.out.println("Reached maximum limit");
			}
		}
	}
	
	static void DecreaseCold(){
		if(switchOf){
			System.out.println("Refrizerator is off");
		}else{
			if(currentTemperature>minCold){
				currentTemperature=currentTemperature-1;
				System.out.println("current temp is: "+currentTemperature);
			}else{
				System.out.println("Reached minimum limit");
			}
		}
	}
	
}