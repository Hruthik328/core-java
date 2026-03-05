class MXPlayerPrime {
	
	static String kannadaShows[] = {
            "Dance Karnataka Dance","Comedy Khiladigalu","Bigg Boss Kannada","Super Minute","Kannada Kogile",
            "Pyate Hudgir Halli Life","Majaa Talkies","Sa Re Ga Ma Pa Kannada","Takadhimitha",
            "Nannamma Super Star","Drama Juniors","Cooku With Kirikku","Sye","Champion",
            "Ismart Jodi Kannada","Super Queen","Yaariguntu Yaarigilla","Hallimane",
            "Thaka Dhimi Tha Dancing Star","Indian","Kick","Raja Rani Kannada",
            "Family Power","MasterChef Kannada","Weekend With Ramesh","No 1 Yaari Kannada",
            "Kannadada Kotyadhipati","Super Talk Time","Dance India Dance Kannada","Star Singer Kannada"
        };

    static String englishShows[] = {
            "Top Gear","MasterChef Australia","Shark Tank US","The Grand Tour","Americas Got Talent",
            "The Voice","American Idol","Survivor","The Amazing Race","Big Brother US",
            "Britains Got Talent","MasterChef US","Hell's Kitchen","Nailed It",
            "The Circle","Too Hot To Handle","Love Island","The X Factor",
            "Project Runway","So You Think You Can Dance","Kitchen Nightmares",
            "Fear Factor","Deal or No Deal","Who Wants To Be A Millionaire",
            "Dancing With The Stars","The Apprentice","Glow Up",
            "Next In Fashion","Iron Chef","Ultimate Beastmaster"
        };

    static String teluguShows[] = {
            "Bigg Boss Telugu","Dance Plus Telugu","Telugu Indian Idol","Comedy Stars","Super Singer Telugu",
            "Dhee","Jabardasth","Extra Jabardasth","Cash","Meelo Evaru Koteeswarudu",
            "Padutha Theeyaga","Sa Re Ga Ma Pa Telugu","Drama Juniors Telugu",
            "Super Mom Telugu","Ismart Jodi Telugu","MasterChef Telugu",
            "Neethone Dance","Adirindi","Rangam","Kirrak Comedy",
            "Champion Telugu","Family Circus","Wow 3","Star Maa Parivaar",
            "Super Queen Telugu","BB Jodi","Local Gangs","Dance Baby Dance",
            "Aata Juniors","Genes"
        };

    static String tamilShows[] = {
            "Bigg Boss Tamil","Cooku With Comali","Super Singer","Dance Jodi Dance","Kalakka Povathu Yaaru",
            "MasterChef Tamil","Survivor Tamil","Sa Re Ga Ma Pa Tamil","Comedy Raja Kalakkal Rani",
            "Start Music","Mr and Mrs Chinnathirai","Jodi No 1","Achamillai Achamillai",
            "Adhu Idhu Yedhu","Super Mom Tamil","Namma Ooru Hero",
            "Kings of Dance","Junior Super Singer","Raja Rani Tamil",
            "Super Queen Tamil","BB Jodigal","Dance Vs Dance",
            "Nadanam Adinam","Top Cooku Dupe Cooku","Tamizha Tamizha",
            "Ungalil Yaar Adutha Prabhudeva","Villa To Village",
            "Champion Tamil","Star Singer Tamil","Comedy Stars Tamil"
        };

    static String malayalamShows[] = {
            "Bigg Boss Malayalam","Top Singer","Star Magic","Comedy Stars Malayalam","Ningalkkum Aakam Kodeeswaran",
            "Super 4","Sa Re Ga Ma Pa Malayalam","D 4 Dance","Comedy Utsavam",
            "Udan Panam","Midukki","Super Dancer Malayalam",
            "MasterChef Malayalam","Survivor Malayalam","Start Music Malayalam",
            "Nadanam","Idea Star Singer","Star Singer Junior",
            "Mylanchi","Dance Dance","Fastest Family First",
            "Onnum Onnum Moonu","Comedy Masters","Rani Maharani",
            "Super Kudumbam","Laughing Villa","Magic Oven",
            "Nammal Thammil","Super Challenge","Cookery Showdown"
        };

    static String hindiShows[] = {
            "Bigg Boss","MTV Roadies","MTV Splitsvilla","Indian Idol","Dance India Dance",
            "Khatron Ke Khiladi","Shark Tank India","MasterChef India",
            "Indias Got Talent","Sa Re Ga Ma Pa","The Voice India",
            "Super Dancer","Comedy Nights With Kapil","The Kapil Sharma Show",
            "Jhalak Dikhhla Jaa","Nach Baliye","Kaun Banega Crorepati",
            "Indias Next Top Model","Dance Plus","Rising Star",
            "Hunarbaaz","Lock Upp","Ace Of Space",
            "Indias Best Dancer","Sa Re Ga Ma Pa Lil Champs",
            "Fear Factor India","Roadies Revolution",
            "Splitsvilla X4","Superstar Singer","Dil Hai Hindustani"
        };
		
		
    public static void main(String[] args) {

        String ottName = "MXPlayer Prime";
		
		

        /*String showLanguage[] = {"Kannada", "English", "Telugu", "Tamil", "Malayalam", "Hindi"};

        String kannadaShows[] = {
            "Dance Karnataka Dance","Comedy Khiladigalu","Bigg Boss Kannada","Super Minute","Kannada Kogile",
            "Pyate Hudgir Halli Life","Majaa Talkies","Sa Re Ga Ma Pa Kannada","Takadhimitha",
            "Nannamma Super Star","Drama Juniors","Cooku With Kirikku","Sye","Champion",
            "Ismart Jodi Kannada","Super Queen","Yaariguntu Yaarigilla","Hallimane",
            "Thaka Dhimi Tha Dancing Star","Indian","Kick","Raja Rani Kannada",
            "Family Power","MasterChef Kannada","Weekend With Ramesh","No 1 Yaari Kannada",
            "Kannadada Kotyadhipati","Super Talk Time","Dance India Dance Kannada","Star Singer Kannada"
        };

        String englishShows[] = {
            "Top Gear","MasterChef Australia","Shark Tank US","The Grand Tour","Americas Got Talent",
            "The Voice","American Idol","Survivor","The Amazing Race","Big Brother US",
            "Britains Got Talent","MasterChef US","Hell's Kitchen","Nailed It",
            "The Circle","Too Hot To Handle","Love Island","The X Factor",
            "Project Runway","So You Think You Can Dance","Kitchen Nightmares",
            "Fear Factor","Deal or No Deal","Who Wants To Be A Millionaire",
            "Dancing With The Stars","The Apprentice","Glow Up",
            "Next In Fashion","Iron Chef","Ultimate Beastmaster"
        };

        String teluguShows[] = {
            "Bigg Boss Telugu","Dance Plus Telugu","Telugu Indian Idol","Comedy Stars","Super Singer Telugu",
            "Dhee","Jabardasth","Extra Jabardasth","Cash","Meelo Evaru Koteeswarudu",
            "Padutha Theeyaga","Sa Re Ga Ma Pa Telugu","Drama Juniors Telugu",
            "Super Mom Telugu","Ismart Jodi Telugu","MasterChef Telugu",
            "Neethone Dance","Adirindi","Rangam","Kirrak Comedy",
            "Champion Telugu","Family Circus","Wow 3","Star Maa Parivaar",
            "Super Queen Telugu","BB Jodi","Local Gangs","Dance Baby Dance",
            "Aata Juniors","Genes"
        };

        String tamilShows[] = {
            "Bigg Boss Tamil","Cooku With Comali","Super Singer","Dance Jodi Dance","Kalakka Povathu Yaaru",
            "MasterChef Tamil","Survivor Tamil","Sa Re Ga Ma Pa Tamil","Comedy Raja Kalakkal Rani",
            "Start Music","Mr and Mrs Chinnathirai","Jodi No 1","Achamillai Achamillai",
            "Adhu Idhu Yedhu","Super Mom Tamil","Namma Ooru Hero",
            "Kings of Dance","Junior Super Singer","Raja Rani Tamil",
            "Super Queen Tamil","BB Jodigal","Dance Vs Dance",
            "Nadanam Adinam","Top Cooku Dupe Cooku","Tamizha Tamizha",
            "Ungalil Yaar Adutha Prabhudeva","Villa To Village",
            "Champion Tamil","Star Singer Tamil","Comedy Stars Tamil"
        };

        String malayalamShows[] = {
            "Bigg Boss Malayalam","Top Singer","Star Magic","Comedy Stars Malayalam","Ningalkkum Aakam Kodeeswaran",
            "Super 4","Sa Re Ga Ma Pa Malayalam","D 4 Dance","Comedy Utsavam",
            "Udan Panam","Midukki","Super Dancer Malayalam",
            "MasterChef Malayalam","Survivor Malayalam","Start Music Malayalam",
            "Nadanam","Idea Star Singer","Star Singer Junior",
            "Mylanchi","Dance Dance","Fastest Family First",
            "Onnum Onnum Moonu","Comedy Masters","Rani Maharani",
            "Super Kudumbam","Laughing Villa","Magic Oven",
            "Nammal Thammil","Super Challenge","Cookery Showdown"
        };

        String hindiShows[] = {
            "Bigg Boss","MTV Roadies","MTV Splitsvilla","Indian Idol","Dance India Dance",
            "Khatron Ke Khiladi","Shark Tank India","MasterChef India",
            "Indias Got Talent","Sa Re Ga Ma Pa","The Voice India",
            "Super Dancer","Comedy Nights With Kapil","The Kapil Sharma Show",
            "Jhalak Dikhhla Jaa","Nach Baliye","Kaun Banega Crorepati",
            "Indias Next Top Model","Dance Plus","Rising Star",
            "Hunarbaaz","Lock Upp","Ace Of Space",
            "Indias Best Dancer","Sa Re Ga Ma Pa Lil Champs",
            "Fear Factor India","Roadies Revolution",
            "Splitsvilla X4","Superstar Singer","Dil Hai Hindustani"
        };

        System.out.println("Welcome to " + ottName);

        System.out.println(showLanguage[0]);
        System.out.println(showLanguage[1]);
        System.out.println(showLanguage[2]);
        System.out.println(showLanguage[3]);
        System.out.println(showLanguage[4]);
        System.out.println(showLanguage[5]);

        System.out.println(kannadaShows[0]);
        System.out.println(kannadaShows[1]);
        System.out.println(kannadaShows[2]);
        System.out.println(kannadaShows[3]);
        System.out.println(kannadaShows[4]);
        System.out.println(kannadaShows[5]);
        System.out.println(kannadaShows[6]);
        System.out.println(kannadaShows[7]);
        System.out.println(kannadaShows[8]);
        System.out.println(kannadaShows[9]);
        System.out.println(kannadaShows[10]);
        System.out.println(kannadaShows[11]);
        System.out.println(kannadaShows[12]);
        System.out.println(kannadaShows[13]);
        System.out.println(kannadaShows[14]);
        System.out.println(kannadaShows[15]);
        System.out.println(kannadaShows[16]);
        System.out.println(kannadaShows[17]);
        System.out.println(kannadaShows[18]);
        System.out.println(kannadaShows[19]);
        System.out.println(kannadaShows[20]);
        System.out.println(kannadaShows[21]);
        System.out.println(kannadaShows[22]);
        System.out.println(kannadaShows[23]);
        System.out.println(kannadaShows[24]);
        System.out.println(kannadaShows[25]);
        System.out.println(kannadaShows[26]);
        System.out.println(kannadaShows[27]);
        System.out.println(kannadaShows[28]);
        System.out.println(kannadaShows[29]);
		
		System.out.println(englishShows[0]);
		System.out.println(englishShows[1]);
		System.out.println(englishShows[2]);
        System.out.println(englishShows[3]);
		System.out.println(englishShows[4]);
		System.out.println(englishShows[5]);
		System.out.println(englishShows[6]);
		System.out.println(englishShows[7]);
		System.out.println(englishShows[8]);
		System.out.println(englishShows[9]);
		System.out.println(englishShows[10]);
		System.out.println(englishShows[11]);
		System.out.println(englishShows[12]);
		System.out.println(englishShows[13]);
		System.out.println(englishShows[14]);
		System.out.println(englishShows[15]);
		System.out.println(englishShows[16]);
		System.out.println(englishShows[17]);
		System.out.println(englishShows[18]);
		System.out.println(englishShows[19]);
		System.out.println(englishShows[20]);
		System.out.println(englishShows[21]);
		System.out.println(englishShows[22]);
		System.out.println(englishShows[23]);
		System.out.println(englishShows[24]);
		System.out.println(englishShows[25]);
		System.out.println(englishShows[26]);
		System.out.println(englishShows[27]);
		System.out.println(englishShows[28]);
		System.out.println(englishShows[29]);

		System.out.println(teluguShows[0]);
		System.out.println(teluguShows[1]);
		System.out.println(teluguShows[2]);
		System.out.println(teluguShows[3]);
		System.out.println(teluguShows[4]);
		System.out.println(teluguShows[5]);
		System.out.println(teluguShows[6]);
		System.out.println(teluguShows[7]);
		System.out.println(teluguShows[8]);
		System.out.println(teluguShows[9]);
		System.out.println(teluguShows[10]);
		System.out.println(teluguShows[11]);
		System.out.println(teluguShows[12]);
		System.out.println(teluguShows[13]);
		System.out.println(teluguShows[14]);
		System.out.println(teluguShows[15]);
		System.out.println(teluguShows[16]);
		System.out.println(teluguShows[17]);
		System.out.println(teluguShows[18]);
		System.out.println(teluguShows[19]);
		System.out.println(teluguShows[20]);
		System.out.println(teluguShows[21]);
		System.out.println(teluguShows[22]);
		System.out.println(teluguShows[23]);
		System.out.println(teluguShows[24]);
		System.out.println(teluguShows[25]);
		System.out.println(teluguShows[26]);
		System.out.println(teluguShows[27]);
		System.out.println(teluguShows[28]);
		System.out.println(teluguShows[29]);

		System.out.println(tamilShows[0]);
		System.out.println(tamilShows[1]);
		System.out.println(tamilShows[2]);
		System.out.println(tamilShows[3]);
		System.out.println(tamilShows[4]);
		System.out.println(tamilShows[5]);
		System.out.println(tamilShows[6]);
		System.out.println(tamilShows[7]);
		System.out.println(tamilShows[8]);
		System.out.println(tamilShows[9]);
		System.out.println(tamilShows[10]);
		System.out.println(tamilShows[11]);
		System.out.println(tamilShows[12]);
		System.out.println(tamilShows[13]);
		System.out.println(tamilShows[14]);
		System.out.println(tamilShows[15]);
		System.out.println(tamilShows[16]);
		System.out.println(tamilShows[17]);
		System.out.println(tamilShows[18]);
		System.out.println(tamilShows[19]);
		System.out.println(tamilShows[20]);
		System.out.println(tamilShows[21]);
		System.out.println(tamilShows[22]);
		System.out.println(tamilShows[23]);
		System.out.println(tamilShows[24]);
		System.out.println(tamilShows[25]);
		System.out.println(tamilShows[26]);
		System.out.println(tamilShows[27]);
		System.out.println(tamilShows[28]);
		System.out.println(tamilShows[29]);

        System.out.println(malayalamShows[0]);
		System.out.println(malayalamShows[1]);
		System.out.println(malayalamShows[2]);
		System.out.println(malayalamShows[3]);
		System.out.println(malayalamShows[4]);
		System.out.println(malayalamShows[5]);
		System.out.println(malayalamShows[6]);
		System.out.println(malayalamShows[7]);
		System.out.println(malayalamShows[8]);
		System.out.println(malayalamShows[9]);
		System.out.println(malayalamShows[10]);
		System.out.println(malayalamShows[11]);
		System.out.println(malayalamShows[12]);
		System.out.println(malayalamShows[13]);
		System.out.println(malayalamShows[14]);
		System.out.println(malayalamShows[15]);
		System.out.println(malayalamShows[16]);
		System.out.println(malayalamShows[17]);
		System.out.println(malayalamShows[18]);
		System.out.println(malayalamShows[19]);
		System.out.println(malayalamShows[20]);
		System.out.println(malayalamShows[21]);
		System.out.println(malayalamShows[22]);
		System.out.println(malayalamShows[23]);
		System.out.println(malayalamShows[24]);
		System.out.println(malayalamShows[25]);
		System.out.println(malayalamShows[26]);
		System.out.println(malayalamShows[27]);
		System.out.println(malayalamShows[28]);
		System.out.println(malayalamShows[29]);

		System.out.println(hindiShows[0]);
		System.out.println(hindiShows[1]);
		System.out.println(hindiShows[2]);
		System.out.println(hindiShows[3]);
		System.out.println(hindiShows[4]);
		System.out.println(hindiShows[5]);
		System.out.println(hindiShows[6]);
		System.out.println(hindiShows[7]);
		System.out.println(hindiShows[8]);
		System.out.println(hindiShows[9]);
		System.out.println(hindiShows[10]);
		System.out.println(hindiShows[11]);
		System.out.println(hindiShows[12]);
		System.out.println(hindiShows[13]);
		System.out.println(hindiShows[14]);
		System.out.println(hindiShows[15]);
		System.out.println(hindiShows[16]);
		System.out.println(hindiShows[17]);
		System.out.println(hindiShows[18]);
		System.out.println(hindiShows[19]);
		System.out.println(hindiShows[20]);
		System.out.println(hindiShows[21]);
		System.out.println(hindiShows[22]);
		System.out.println(hindiShows[23]);
		System.out.println(hindiShows[24]);
		System.out.println(hindiShows[25]);
		System.out.println(hindiShows[26]);
		System.out.println(hindiShows[27]);
		System.out.println(hindiShows[28]);
		System.out.println(hindiShows[29]);

 String kannadaOne = kannadaShows[0]; System.out.println(kannadaOne);
        String kannadaTwo = kannadaShows[1]; System.out.println(kannadaTwo);
        String kannadaThree = kannadaShows[2]; System.out.println(kannadaThree);
        String kannadaFour = kannadaShows[3]; System.out.println(kannadaFour);
        String kannadaFive = kannadaShows[4]; System.out.println(kannadaFive);
        String kannadaSix = kannadaShows[5]; System.out.println(kannadaSix);
        String kannadaSeven = kannadaShows[6]; System.out.println(kannadaSeven);
        String kannadaEight = kannadaShows[7]; System.out.println(kannadaEight);
        String kannadaNine = kannadaShows[8]; System.out.println(kannadaNine);
        String kannadaTen = kannadaShows[9]; System.out.println(kannadaTen);
        String kannadaEleven = kannadaShows[10]; System.out.println(kannadaEleven);
        String kannadaTwelve = kannadaShows[11]; System.out.println(kannadaTwelve);
        String kannadaThirteen = kannadaShows[12]; System.out.println(kannadaThirteen);
        String kannadaFourteen = kannadaShows[13]; System.out.println(kannadaFourteen);
        String kannadaFifteen = kannadaShows[14]; System.out.println(kannadaFifteen);
        String kannadaSixteen = kannadaShows[15]; System.out.println(kannadaSixteen);
        String kannadaSeventeen = kannadaShows[16]; System.out.println(kannadaSeventeen);
        String kannadaEighteen = kannadaShows[17]; System.out.println(kannadaEighteen);
        String kannadaNineteen = kannadaShows[18]; System.out.println(kannadaNineteen);
        String kannadaTwenty = kannadaShows[19]; System.out.println(kannadaTwenty);
        String kannadaTwentyOne = kannadaShows[20]; System.out.println(kannadaTwentyOne);
        String kannadaTwentyTwo = kannadaShows[21]; System.out.println(kannadaTwentyTwo);
        String kannadaTwentyThree = kannadaShows[22]; System.out.println(kannadaTwentyThree);
        String kannadaTwentyFour = kannadaShows[23]; System.out.println(kannadaTwentyFour);
        String kannadaTwentyFive = kannadaShows[24]; System.out.println(kannadaTwentyFive);
        String kannadaTwentySix = kannadaShows[25]; System.out.println(kannadaTwentySix);
        String kannadaTwentySeven = kannadaShows[26]; System.out.println(kannadaTwentySeven);
        String kannadaTwentyEight = kannadaShows[27]; System.out.println(kannadaTwentyEight);
        String kannadaTwentyNine = kannadaShows[28]; System.out.println(kannadaTwentyNine);
        String kannadaThirty = kannadaShows[29]; System.out.println(kannadaThirty);

        // English Series
        String englishOne = englishShows[0]; System.out.println(englishOne);
        String englishTwo = englishShows[1]; System.out.println(englishTwo);
        String englishThree = englishShows[2]; System.out.println(englishThree);
        String englishFour = englishShows[3]; System.out.println(englishFour);
        String englishFive = englishShows[4]; System.out.println(englishFive);
        String englishSix = englishShows[5]; System.out.println(englishSix);
        String englishSeven = englishShows[6]; System.out.println(englishSeven);
        String englishEight = englishShows[7]; System.out.println(englishEight);
        String englishNine = englishShows[8]; System.out.println(englishNine);
        String englishTen = englishShows[9]; System.out.println(englishTen);
        String englishEleven = englishShows[10]; System.out.println(englishEleven);
        String englishTwelve = englishShows[11]; System.out.println(englishTwelve);
        String englishThirteen = englishShows[12]; System.out.println(englishThirteen);
        String englishFourteen = englishShows[13]; System.out.println(englishFourteen);
        String englishFifteen = englishShows[14]; System.out.println(englishFifteen);
        String englishSixteen = englishShows[15]; System.out.println(englishSixteen);
        String englishSeventeen = englishShows[16]; System.out.println(englishSeventeen);
        String englishEighteen = englishShows[17]; System.out.println(englishEighteen);
        String englishNineteen = englishShows[18]; System.out.println(englishNineteen);
        String englishTwenty = englishShows[19]; System.out.println(englishTwenty);
        String englishTwentyOne = englishShows[20]; System.out.println(englishTwentyOne);
        String englishTwentyTwo = englishShows[21]; System.out.println(englishTwentyTwo);
        String englishTwentyThree = englishShows[22]; System.out.println(englishTwentyThree);
        String englishTwentyFour = englishShows[23]; System.out.println(englishTwentyFour);
        String englishTwentyFive = englishShows[24]; System.out.println(englishTwentyFive);
        String englishTwentySix = englishShows[25]; System.out.println(englishTwentySix);
        String englishTwentySeven = englishShows[26]; System.out.println(englishTwentySeven);
        String englishTwentyEight = englishShows[27]; System.out.println(englishTwentyEight);
        String englishTwentyNine = englishShows[28]; System.out.println(englishTwentyNine);
        String englishThirty = englishShows[29]; System.out.println(englishThirty);

        // Telugu Series
        String teluguOne = teluguShows[0]; System.out.println(teluguOne);
        String teluguTwo = teluguShows[1]; System.out.println(teluguTwo);
        String teluguThree = teluguShows[2]; System.out.println(teluguThree);
        String teluguFour = teluguShows[3]; System.out.println(teluguFour);
        String teluguFive = teluguShows[4]; System.out.println(teluguFive);
        String teluguSix = teluguShows[5]; System.out.println(teluguSix);
        String teluguSeven = teluguShows[6]; System.out.println(teluguSeven);
        String teluguEight = teluguShows[7]; System.out.println(teluguEight);
        String teluguNine = teluguShows[8]; System.out.println(teluguNine);
        String teluguTen = teluguShows[9]; System.out.println(teluguTen);
        String teluguEleven = teluguShows[10]; System.out.println(teluguEleven);
        String teluguTwelve = teluguShows[11]; System.out.println(teluguTwelve);
        String teluguThirteen = teluguShows[12]; System.out.println(teluguThirteen);
        String teluguFourteen = teluguShows[13]; System.out.println(teluguFourteen);
        String teluguFifteen = teluguShows[14]; System.out.println(teluguFifteen);
        String teluguSixteen = teluguShows[15]; System.out.println(teluguSixteen);
        String teluguSeventeen = teluguShows[16]; System.out.println(teluguSeventeen);
        String teluguEighteen = teluguShows[17]; System.out.println(teluguEighteen);
        String teluguNineteen = teluguShows[18]; System.out.println(teluguNineteen);
        String teluguTwenty = teluguShows[19]; System.out.println(teluguTwenty);
        String teluguTwentyOne = teluguShows[20]; System.out.println(teluguTwentyOne);
        String teluguTwentyTwo = teluguShows[21]; System.out.println(teluguTwentyTwo);
        String teluguTwentyThree = teluguShows[22]; System.out.println(teluguTwentyThree);
        String teluguTwentyFour = teluguShows[23]; System.out.println(teluguTwentyFour);
        String teluguTwentyFive = teluguShows[24]; System.out.println(teluguTwentyFive);
        String teluguTwentySix = teluguShows[25]; System.out.println(teluguTwentySix);
        String teluguTwentySeven = teluguShows[26]; System.out.println(teluguTwentySeven);
        String teluguTwentyEight = teluguShows[27]; System.out.println(teluguTwentyEight);
        String teluguTwentyNine = teluguShows[28]; System.out.println(teluguTwentyNine);
        String teluguThirty = teluguShows[29]; System.out.println(teluguThirty);

        // Tamil Series
        String tamilOne = tamilShows[0]; System.out.println(tamilOne);
        String tamilTwo = tamilShows[1]; System.out.println(tamilTwo);
        String tamilThree = tamilShows[2]; System.out.println(tamilThree);
        String tamilFour = tamilShows[3]; System.out.println(tamilFour);
        String tamilFive = tamilShows[4]; System.out.println(tamilFive);
        String tamilSix = tamilShows[5]; System.out.println(tamilSix);
        String tamilSeven = tamilShows[6]; System.out.println(tamilSeven);
        String tamilEight = tamilShows[7]; System.out.println(tamilEight);
        String tamilNine = tamilShows[8]; System.out.println(tamilNine);
        String tamilTen = tamilShows[9]; System.out.println(tamilTen);
        String tamilEleven = tamilShows[10]; System.out.println(tamilEleven);
        String tamilTwelve = tamilShows[11]; System.out.println(tamilTwelve);
        String tamilThirteen = tamilShows[12]; System.out.println(tamilThirteen);
        String tamilFourteen = tamilShows[13]; System.out.println(tamilFourteen);
        String tamilFifteen = tamilShows[14]; System.out.println(tamilFifteen);
        String tamilSixteen = tamilShows[15]; System.out.println(tamilSixteen);
        String tamilSeventeen = tamilShows[16]; System.out.println(tamilSeventeen);
        String tamilEighteen = tamilShows[17]; System.out.println(tamilEighteen);
        String tamilNineteen = tamilShows[18]; System.out.println(tamilNineteen);
        String tamilTwenty = tamilShows[19]; System.out.println(tamilTwenty);
        String tamilTwentyOne = tamilShows[20]; System.out.println(tamilTwentyOne);
        String tamilTwentyTwo = tamilShows[21]; System.out.println(tamilTwentyTwo);
        String tamilTwentyThree = tamilShows[22]; System.out.println(tamilTwentyThree);
        String tamilTwentyFour = tamilShows[23]; System.out.println(tamilTwentyFour);
        String tamilTwentyFive = tamilShows[24]; System.out.println(tamilTwentyFive);
        String tamilTwentySix = tamilShows[25]; System.out.println(tamilTwentySix);
        String tamilTwentySeven = tamilShows[26]; System.out.println(tamilTwentySeven);
        String tamilTwentyEight = tamilShows[27]; System.out.println(tamilTwentyEight);
        String tamilTwentyNine = tamilShows[28]; System.out.println(tamilTwentyNine);
        String tamilThirty = tamilShows[29]; System.out.println(tamilThirty);

        // Malayalam Series
        String malayalamOne = malayalamShows[0]; System.out.println(malayalamOne);
        String malayalamTwo = malayalamShows[1]; System.out.println(malayalamTwo);
        String malayalamThree = malayalamShows[2]; System.out.println(malayalamThree);
        String malayalamFour = malayalamShows[3]; System.out.println(malayalamFour);
        String malayalamFive = malayalamShows[4]; System.out.println(malayalamFive);
        String malayalamSix = malayalamShows[5]; System.out.println(malayalamSix);
        String malayalamSeven = malayalamShows[6]; System.out.println(malayalamSeven);
        String malayalamEight = malayalamShows[7]; System.out.println(malayalamEight);
        String malayalamNine = malayalamShows[8]; System.out.println(malayalamNine);
        String malayalamTen = malayalamShows[9]; System.out.println(malayalamTen);
        String malayalamEleven = malayalamShows[10]; System.out.println(malayalamEleven);
        String malayalamTwelve = malayalamShows[11]; System.out.println(malayalamTwelve);
        String malayalamThirteen = malayalamShows[12]; System.out.println(malayalamThirteen);
        String malayalamFourteen = malayalamShows[13]; System.out.println(malayalamFourteen);
        String malayalamFifteen = malayalamShows[14]; System.out.println(malayalamFifteen);
        String malayalamSixteen = malayalamShows[15]; System.out.println(malayalamSixteen);
        String malayalamSeventeen = malayalamShows[16]; System.out.println(malayalamSeventeen);
        String malayalamEighteen = malayalamShows[17]; System.out.println(malayalamEighteen);
        String malayalamNineteen = malayalamShows[18]; System.out.println(malayalamNineteen);
        String malayalamTwenty = malayalamShows[19]; System.out.println(malayalamTwenty);
        String malayalamTwentyOne = malayalamShows[20]; System.out.println(malayalamTwentyOne);
        String malayalamTwentyTwo = malayalamShows[21]; System.out.println(malayalamTwentyTwo);
        String malayalamTwentyThree = malayalamShows[22]; System.out.println(malayalamTwentyThree);
        String malayalamTwentyFour = malayalamShows[23]; System.out.println(malayalamTwentyFour);
        String malayalamTwentyFive = malayalamShows[24]; System.out.println(malayalamTwentyFive);
        String malayalamTwentySix = malayalamShows[25]; System.out.println(malayalamTwentySix);
        String malayalamTwentySeven = malayalamShows[26]; System.out.println(malayalamTwentySeven);
        String malayalamTwentyEight = malayalamShows[27]; System.out.println(malayalamTwentyEight);
        String malayalamTwentyNine = malayalamShows[28]; System.out.println(malayalamTwentyNine);
        String malayalamThirty = malayalamShows[29]; System.out.println(malayalamThirty);

        // Hindi Series
        String hindiOne = hindiShows[0]; System.out.println(hindiOne);
        String hindiTwo = hindiShows[1]; System.out.println(hindiTwo);
        String hindiThree = hindiShows[2]; System.out.println(hindiThree);
        String hindiFour = hindiShows[3]; System.out.println(hindiFour);
        String hindiFive = hindiShows[4]; System.out.println(hindiFive);
        String hindiSix = hindiShows[5]; System.out.println(hindiSix);
        String hindiSeven = hindiShows[6]; System.out.println(hindiSeven);
        String hindiEight = hindiShows[7]; System.out.println(hindiEight);
        String hindiNine = hindiShows[8]; System.out.println(hindiNine);
        String hindiTen = hindiShows[9]; System.out.println(hindiTen);
        String hindiEleven = hindiShows[10]; System.out.println(hindiEleven);
        String hindiTwelve = hindiShows[11]; System.out.println(hindiTwelve);
        String hindiThirteen = hindiShows[12]; System.out.println(hindiThirteen);
        String hindiFourteen = hindiShows[13]; System.out.println(hindiFourteen);
        String hindiFifteen = hindiShows[14]; System.out.println(hindiFifteen);
        String hindiSixteen = hindiShows[15]; System.out.println(hindiSixteen);
        String hindiSeventeen = hindiShows[16]; System.out.println(hindiSeventeen);
        String hindiEighteen = hindiShows[17]; System.out.println(hindiEighteen);
        String hindiNineteen = hindiShows[18]; System.out.println(hindiNineteen);
        String hindiTwenty = hindiShows[19]; System.out.println(hindiTwenty);
        String hindiTwentyOne = hindiShows[20]; System.out.println(hindiTwentyOne);
        String hindiTwentyTwo = hindiShows[21]; System.out.println(hindiTwentyTwo);
        String hindiTwentyThree = hindiShows[22]; System.out.println(hindiTwentyThree);
        String hindiTwentyFour = hindiShows[23]; System.out.println(hindiTwentyFour);
        String hindiTwentyFive = hindiShows[24]; System.out.println(hindiTwentyFive);
        String hindiTwentySix = hindiShows[25]; System.out.println(hindiTwentySix);
        String hindiTwentySeven = hindiShows[26]; System.out.println(hindiTwentySeven);
        String hindiTwentyEight = hindiShows[27]; System.out.println(hindiTwentyEight);
        String hindiTwentyNine = hindiShows[28]; System.out.println(hindiTwentyNine);
        String hindiThirty = hindiShows[29]; System.out.println(hindiThirty);
		
		
String kannadaOne = "Dance Karnataka Dance";
String kannadaTwo = "Comedy Khiladigalu";
String kannadaThree = "Bigg Boss Kannada";
String kannadaFour = "Super Minute";
String kannadaFive = "Kannada Kogile";
String kannadaSix = "Pyate Hudgir Halli Life";
String kannadaSeven = "Majaa Talkies";
String kannadaEight = "Sa Re Ga Ma Pa Kannada";
String kannadaNine = "Takadhimitha";
String kannadaTen = "Nannamma Super Star";
String kannadaEleven = "Drama Juniors";
String kannadaTwelve = "Cooku With Kirikku";
String kannadaThirteen = "Sye";
String kannadaFourteen = "Champion";
String kannadaFifteen = "Ismart Jodi Kannada";
String kannadaSixteen = "Super Queen";
String kannadaSeventeen = "Yaariguntu Yaarigilla";
String kannadaEighteen = "Hallimane";
String kannadaNineteen = "Thaka Dhimi Tha Dancing Star";
String kannadaTwenty = "Indian";
String kannadaTwentyOne = "Kick";
String kannadaTwentyTwo = "Raja Rani Kannada";
String kannadaTwentyThree = "Family Power";
String kannadaTwentyFour = "MasterChef Kannada";
String kannadaTwentyFive = "Weekend With Ramesh";
String kannadaTwentySix = "No 1 Yaari Kannada";
String kannadaTwentySeven = "Kannadada Kotyadhipati";
String kannadaTwentyEight = "Super Talk Time";
String kannadaTwentyNine = "Dance India Dance Kannada";
String kannadaThirty = "Star Singer Kannada";

String englishOne = "Top Gear";
String englishTwo = "MasterChef Australia";
String englishThree = "Shark Tank US";
String englishFour = "The Grand Tour";
String englishFive = "Americas Got Talent";
String englishSix = "The Voice";
String englishSeven = "American Idol";
String englishEight = "Survivor";
String englishNine = "The Amazing Race";
String englishTen = "Big Brother US";
String englishEleven = "Britains Got Talent";
String englishTwelve = "MasterChef US";
String englishThirteen = "Hell's Kitchen";
String englishFourteen = "Nailed It";
String englishFifteen = "The Circle";
String englishSixteen = "Too Hot To Handle";
String englishSeventeen = "Love Island";
String englishEighteen = "The X Factor";
String englishNineteen = "Project Runway";
String englishTwenty = "So You Think You Can Dance";
String englishTwentyOne = "Kitchen Nightmares";
String englishTwentyTwo = "Fear Factor";
String englishTwentyThree = "Deal or No Deal";
String englishTwentyFour = "Who Wants To Be A Millionaire";
String englishTwentyFive = "Dancing With The Stars";
String englishTwentySix = "The Apprentice";
String englishTwentySeven = "Glow Up";
String englishTwentyEight = "Next In Fashion";
String englishTwentyNine = "Iron Chef";
String englishThirty = "Ultimate Beastmaster";

String teluguOne = "Bigg Boss Telugu";
String teluguTwo = "Dance Plus Telugu";
String teluguThree = "Telugu Indian Idol";
String teluguFour = "Comedy Stars";
String teluguFive = "Super Singer Telugu";
String teluguSix = "Dhee";
String teluguSeven = "Jabardasth";
String teluguEight = "Extra Jabardasth";
String teluguNine = "Cash";
String teluguTen = "Meelo Evaru Koteeswarudu";
String teluguEleven = "Padutha Theeyaga";
String teluguTwelve = "Sa Re Ga Ma Pa Telugu";
String teluguThirteen = "Drama Juniors Telugu";
String teluguFourteen = "Super Mom Telugu";
String teluguFifteen = "Ismart Jodi Telugu";
String teluguSixteen = "MasterChef Telugu";
String teluguSeventeen = "Neethone Dance";
String teluguEighteen = "Adirindi";
String teluguNineteen = "Rangam";
String teluguTwenty = "Kirrak Comedy";
String teluguTwentyOne = "Champion Telugu";
String teluguTwentyTwo = "Family Circus";
String teluguTwentyThree = "Wow 3";
String teluguTwentyFour = "Star Maa Parivaar";
String teluguTwentyFive = "Super Queen Telugu";
String teluguTwentySix = "BB Jodi";
String teluguTwentySeven = "Local Gangs";
String teluguTwentyEight = "Dance Baby Dance";
String teluguTwentyNine = "Aata Juniors";
String teluguThirty = "Genes";

String tamilOne = "Bigg Boss Tamil";
String tamilTwo = "Cooku With Comali";
String tamilThree = "Super Singer";
String tamilFour = "Dance Jodi Dance";
String tamilFive = "Kalakka Povathu Yaaru";
String tamilSix = "MasterChef Tamil";
String tamilSeven = "Survivor Tamil";
String tamilEight = "Sa Re Ga Ma Pa Tamil";
String tamilNine = "Comedy Raja Kalakkal Rani";
String tamilTen = "Start Music";
String tamilEleven = "Mr and Mrs Chinnathirai";
String tamilTwelve = "Jodi No 1";
String tamilThirteen = "Achamillai Achamillai";
String tamilFourteen = "Adhu Idhu Yedhu";
String tamilFifteen = "Super Mom Tamil";
String tamilSixteen = "Namma Ooru Hero";
String tamilSeventeen = "Kings of Dance";
String tamilEighteen = "Junior Super Singer";
String tamilNineteen = "Raja Rani Tamil";
String tamilTwenty = "Super Queen Tamil";
String tamilTwentyOne = "BB Jodigal";
String tamilTwentyTwo = "Dance Vs Dance";
String tamilTwentyThree = "Nadanam Adinam";
String tamilTwentyFour = "Top Cooku Dupe Cooku";
String tamilTwentyFive = "Tamizha Tamizha";
String tamilTwentySix = "Ungalil Yaar Adutha Prabhudeva";
String tamilTwentySeven = "Villa To Village";
String tamilTwentyEight = "Champion Tamil";
String tamilTwentyNine = "Star Singer Tamil";
String tamilThirty = "Comedy Stars Tamil";

String malayalamOne = "Bigg Boss Malayalam";
String malayalamTwo = "Top Singer";
String malayalamThree = "Star Magic";
String malayalamFour = "Comedy Stars Malayalam";
String malayalamFive = "Ningalkkum Aakam Kodeeswaran";
String malayalamSix = "Super 4";
String malayalamSeven = "Sa Re Ga Ma Pa Malayalam";
String malayalamEight = "D 4 Dance";
String malayalamNine = "Comedy Utsavam";
String malayalamTen = "Udan Panam";
String malayalamEleven = "Midukki";
String malayalamTwelve = "Super Dancer Malayalam";
String malayalamThirteen = "MasterChef Malayalam";
String malayalamFourteen = "Survivor Malayalam";
String malayalamFifteen = "Start Music Malayalam";
String malayalamSixteen = "Nadanam";
String malayalamSeventeen = "Idea Star Singer";
String malayalamEighteen = "Star Singer Junior";
String malayalamNineteen = "Mylanchi";
String malayalamTwenty = "Dance Dance";
String malayalamTwentyOne = "Fastest Family First";
String malayalamTwentyTwo = "Onnum Onnum Moonu";
String malayalamTwentyThree = "Comedy Masters";
String malayalamTwentyFour = "Rani Maharani";
String malayalamTwentyFive = "Super Kudumbam";
String malayalamTwentySix = "Laughing Villa";
String malayalamTwentySeven = "Magic Oven";
String malayalamTwentyEight = "Nammal Thammil";
String malayalamTwentyNine = "Super Challenge";
String malayalamThirty = "Cookery Showdown";

String hindiOne = "Bigg Boss";
String hindiTwo = "MTV Roadies";
String hindiThree = "MTV Splitsvilla";
String hindiFour = "Indian Idol";
String hindiFive = "Dance India Dance";
String hindiSix = "Khatron Ke Khiladi";
String hindiSeven = "Shark Tank India";
String hindiEight = "MasterChef India";
String hindiNine = "Indias Got Talent";
String hindiTen = "Sa Re Ga Ma Pa";
String hindiEleven = "The Voice India";
String hindiTwelve = "Super Dancer";
String hindiThirteen = "Comedy Nights With Kapil";
String hindiFourteen = "The Kapil Sharma Show";
String hindiFifteen = "Jhalak Dikhhla Jaa";
String hindiSixteen = "Nach Baliye";
String hindiSeventeen = "Kaun Banega Crorepati";
String hindiEighteen = "Indias Next Top Model";
String hindiNineteen = "Dance Plus";
String hindiTwenty = "Rising Star";
String hindiTwentyOne = "Hunarbaaz";
String hindiTwentyTwo = "Lock Upp";
String hindiTwentyThree = "Ace Of Space";
String hindiTwentyFour = "Indias Best Dancer";
String hindiTwentyFive = "Sa Re Ga Ma Pa Lil Champs";
String hindiTwentySix = "Fear Factor India";
String hindiTwentySeven = "Roadies Revolution";
String hindiTwentyEight = "Splitsvilla X4";
String hindiTwentyNine = "Superstar Singer";
String hindiThirty = "Dil Hai Hindustani";



String kannadaShows[] = {
    kannadaOne, kannadaTwo, kannadaThree, kannadaFour, kannadaFive,
    kannadaSix, kannadaSeven, kannadaEight, kannadaNine, kannadaTen,
    kannadaEleven, kannadaTwelve, kannadaThirteen, kannadaFourteen, kannadaFifteen,
    kannadaSixteen, kannadaSeventeen, kannadaEighteen, kannadaNineteen, kannadaTwenty,
    kannadaTwentyOne, kannadaTwentyTwo, kannadaTwentyThree, kannadaTwentyFour, kannadaTwentyFive,
    kannadaTwentySix, kannadaTwentySeven, kannadaTwentyEight, kannadaTwentyNine, kannadaThirty
};

for(String kannadaShow : kannadaShows)
	System.out.println(kannadaShow);

String englishShows[] = {
    englishOne, englishTwo, englishThree, englishFour, englishFive,
    englishSix, englishSeven, englishEight, englishNine, englishTen,
    englishEleven, englishTwelve, englishThirteen, englishFourteen, englishFifteen,
    englishSixteen, englishSeventeen, englishEighteen, englishNineteen, englishTwenty,
    englishTwentyOne, englishTwentyTwo, englishTwentyThree, englishTwentyFour, englishTwentyFive,
    englishTwentySix, englishTwentySeven, englishTwentyEight, englishTwentyNine, englishThirty
};
for(String englishShow: englishShows)
	System.out.println(englishShow);


String teluguShows[] = {
    teluguOne, teluguTwo, teluguThree, teluguFour, teluguFive,
    teluguSix, teluguSeven, teluguEight, teluguNine, teluguTen,
    teluguEleven, teluguTwelve, teluguThirteen, teluguFourteen, teluguFifteen,
    teluguSixteen, teluguSeventeen, teluguEighteen, teluguNineteen, teluguTwenty,
    teluguTwentyOne, teluguTwentyTwo, teluguTwentyThree, teluguTwentyFour, teluguTwentyFive,
    teluguTwentySix, teluguTwentySeven, teluguTwentyEight, teluguTwentyNine, teluguThirty
};
 for(String teluguShow : teluguShows)
	 System.out.println(teluguShow);

String tamilShows[] = {
    tamilOne, tamilTwo, tamilThree, tamilFour, tamilFive,
    tamilSix, tamilSeven, tamilEight, tamilNine, tamilTen,
    tamilEleven, tamilTwelve, tamilThirteen, tamilFourteen, tamilFifteen,
    tamilSixteen, tamilSeventeen, tamilEighteen, tamilNineteen, tamilTwenty,
    tamilTwentyOne, tamilTwentyTwo, tamilTwentyThree, tamilTwentyFour, tamilTwentyFive,
    tamilTwentySix, tamilTwentySeven, tamilTwentyEight, tamilTwentyNine, tamilThirty
};
    for(String tamilShow : tamilShows)
		System.out.println(tamilShow);

String malayalamShows[] = {
    malayalamOne, malayalamTwo, malayalamThree, malayalamFour, malayalamFive,
    malayalamSix, malayalamSeven, malayalamEight, malayalamNine, malayalamTen,
    malayalamEleven, malayalamTwelve, malayalamThirteen, malayalamFourteen, malayalamFifteen,
    malayalamSixteen, malayalamSeventeen, malayalamEighteen, malayalamNineteen, malayalamTwenty,
    malayalamTwentyOne, malayalamTwentyTwo, malayalamTwentyThree, malayalamTwentyFour, malayalamTwentyFive,
    malayalamTwentySix, malayalamTwentySeven, malayalamTwentyEight, malayalamTwentyNine, malayalamThirty
};
     for(String malayalamShow : malayalamShows)
		 System.out.println(malayalamShow);

String hindiShows[] = {
    hindiOne, hindiTwo, hindiThree, hindiFour, hindiFive,
    hindiSix, hindiSeven, hindiEight, hindiNine, hindiTen,
    hindiEleven, hindiTwelve, hindiThirteen, hindiFourteen, hindiFifteen,
    hindiSixteen, hindiSeventeen, hindiEighteen, hindiNineteen, hindiTwenty,
    hindiTwentyOne, hindiTwentyTwo, hindiTwentyThree, hindiTwentyFour, hindiTwentyFive,
    hindiTwentySix, hindiTwentySeven, hindiTwentyEight, hindiTwentyNine, hindiThirty
};
    for(String hindiShow : hindiShows)
		System.out.println(hindiShow);*/


     getKannadaShows();
	 
	 getEnglishShow();
	 
	 getTelugushow();
	 
	 getTamilShow();
	 
	 getMalayalamShows();
	 
	 getHindiShows();


    }
	
	static void getKannadaShows(){
		for(String kannadaShow : kannadaShows){
			System.out.println(kannadaShow);
		}
	}
	
	static void getEnglishShow(){
		for(String englishShow : englishShows){
		System.out.println(englishShow);
		}
	}
	static void getTelugushow(){
		for(String teluguShow : teluguShows) {
			System.out.println(teluguShow);
		}
	}
	
	static void getTamilShow(){
		for(String tamilShow : tamilShows) {
			System.out.println(tamilShow);
		}
	}
			
	static void getMalayalamShows(){
		for(String malayalamShow : malayalamShows) {
			System.out.println(malayalamShow);
		}
	}
			
    static void getHindiShows(){
		for(String hindiShow : hindiShows) {
		    System.out.println(hindiShow);
	    }
	}
			
}