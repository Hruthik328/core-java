class PenRunner {
    public static void main(String[] args) {

        Pen p1 = new Pen();
        p1.penId = 1;
        p1.brand = "Reynolds";
        p1.color = "Blue";

        Pen p2 = new Pen();
        p2.penId = 2;
        p2.brand = "Cello";
        p2.color = "Black";

        Pen p3 = new Pen();
        p3.penId = 3;
        p3.brand = "Parker";
        p3.color = "Red";

        Pen p4 = new Pen();
        p4.penId = 4;
        p4.brand = "Flair";
        p4.color = "Green";

        Pen p5 = new Pen();
        p5.penId = 5;
        p5.brand = "Classmate";
        p5.color = "Blue";

        Pen p6 = new Pen();
        p6.penId = 6;
        p6.brand = "Add Gel";
        p6.color = "Black";

        Pen p7 = new Pen();
        p7.penId = 7;
        p7.brand = "Lexi";
        p7.color = "Red";

        Pen p8 = new Pen();
        p8.penId = 8;
        p8.brand = "Linc";
        p8.color = "Blue";

        Pen p9 = new Pen();
        p9.penId = 9;
        p9.brand = "Pentonic";
        p9.color = "Black";

        Pen p10 = new Pen();
        p10.penId = 10;
        p10.brand = "Pilot";
        p10.color = "Green";

        Pen pens[] = new Pen[10];

        pens[0] = p1;
        pens[1] = p2;
        pens[2] = p3;
        pens[3] = p4;
        pens[4] = p5;
        pens[5] = p6;
        pens[6] = p7;
        pens[7] = p8;
        pens[8] = p9;
        pens[9] = p10;

        for (Pen p : pens) {
            System.out.println("ID: " + p.penId);
            System.out.println("Brand: " + p.brand);
            System.out.println("Color: " + p.color);
            
        }
    }
}