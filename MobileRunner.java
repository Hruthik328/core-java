class MobileRunner {
    public static void main(String[] args) {

        Mobile m1 = new Mobile();
        m1.mobileId = 1;
        m1.brand = "Samsung";
        m1.color = "Black";

        Mobile m2 = new Mobile();
        m2.mobileId = 2;
        m2.brand = "Apple";
        m2.color = "White";

        Mobile m3 = new Mobile();
        m3.mobileId = 3;
        m3.brand = "OnePlus";
        m3.color = "Blue";

        Mobile m4 = new Mobile();
        m4.mobileId = 4;
        m4.brand = "Vivo";
        m4.color = "Green";

        Mobile m5 = new Mobile();
        m5.mobileId = 5;
        m5.brand = "Oppo";
        m5.color = "Red";

        Mobile m6 = new Mobile();
        m6.mobileId = 6;
        m6.brand = "Realme";
        m6.color = "Yellow";

        Mobile m7 = new Mobile();
        m7.mobileId = 7;
        m7.brand = "Nokia";
        m7.color = "Gray";

        Mobile m8 = new Mobile();
        m8.mobileId = 8;
        m8.brand = "Motorola";
        m8.color = "Purple";

        Mobile m9 = new Mobile();
        m9.mobileId = 9;
        m9.brand = "Pixel";
        m9.color = "Silver";

        Mobile m10 = new Mobile();
        m10.mobileId = 10;
        m10.brand = "Redmi";
        m10.color = "Gold";

        Mobile mobiles[] = new Mobile[10];

        mobiles[0] = m1;
        mobiles[1] = m2;
        mobiles[2] = m3;
        mobiles[3] = m4;
        mobiles[4] = m5;
        mobiles[5] = m6;
        mobiles[6] = m7;
        mobiles[7] = m8;
        mobiles[8] = m9;
        mobiles[9] = m10;

        for (Mobile m : mobiles) {
            System.out.println("ID: " + m.mobileId);
            System.out.println("Brand: " + m.brand);
            System.out.println("Color: " + m.color);
            
        }
    }
}