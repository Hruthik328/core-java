class HeadPhones{

    static boolean isOn = true;
	
    static int currentVolume = 5;
    static int maxVolume = 9;
    static int minVolume = 0;

    static void increaseVolume() {

        if(isOn) {

            if(currentVolume < maxVolume) {
                currentVolume++;
                System.out.println("Volume Increased to: " + volume);
            }
            else {
                System.out.println("Volume already at Maximum: " + maxVolume);
            }

        }
        else {
            System.out.println("HeadPhones is OFF");
        }

    }

    static void decreaseVolume() {

        if(isOn) {

            if(currentVolume > minVolume) {
                currentVolume--;
                System.out.println("Volume Decreased to: " + volume);
            }
            else {
                System.out.println("Volume already at Minimum: " + minVolume);
            }

        }
        else {
            System.out.println("Headphone is OFF");
        }

    }
}

