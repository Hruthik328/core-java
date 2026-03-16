class AirCooler{
	static boolean isOn=true;
	static int maxAirVolume=5;
	static int minAirVolume=0;
	static int currentVolume=3;
	
	static void IncreaseVolume(){
		if(isOn){
			if(currentVolume<maxAirVolume){
				currentVolume++;
				System.out.println("volume increased to: "+currentVolume);
			}
		}else{
			System.out.println("Reached maximum limit");
		}
	}
	
	static void DecreaseVolume(){
		if(isOn){
			if(currentVolume>minAirVolume){
				currentVolume--;
				System.out.println("volume decreased to: "+currentVolume);
			}
		}else{
			System.out.println("Reachedminmum limit");
		}
	}
}