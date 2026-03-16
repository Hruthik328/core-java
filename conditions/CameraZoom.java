class CameraZoom{
	static boolean isOn=true;
	static int maxZoom=10;
	static int minZoom=1;
	static int currentZoom=3;

	static void increaseZoom(){
		if(isOn){
			if(currentZoom<maxZoom){
				currentZoom++;
				System.out.println("Zoom increased to: "+currentZoom);
			}else{
				System.out.println("Reached maximum zoom");
			}
		}
	}

	static void decreaseZoom(){
		if(isOn){
			if(currentZoom>minZoom){
				currentZoom--;
				System.out.println("Zoom decreased to: "+currentZoom);
			}else{
				System.out.println("Reached minimum zoom");
			}
		}
	}
}