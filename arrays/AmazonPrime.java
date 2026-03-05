class AmazonPrime {
	static String kannadaSeries[] = {
            "Humble Politician Nograj","Loose Connection","Gultoo","Honeymoon","By Mistake",
            "Family Pack","Aani Maani","Kirik Party Series","Love Mocktail Series","Dia Series",
            "Avane Srimannarayana Series","Operation Alamelamma Series","Rama Rama Re Series",
            "U Turn Kannada Series","Kavaludaari Series","Bell Bottom Series","Mayabazar 2016 Series",
            "Sarkari Hi Pra Shaale Series","Ondu Motteya Kathe Series","Godhi Banna Sadharana Mykattu Series",
            "Chamak Series","KGF Chapter Series","Yuvarathnaa Series","Roberrt Series",
            "Raajakumara Series","Tagaru Series","Kotigobba Series","Vikrant Rona Series",
            "James Series","777 Charlie Series"
        };

        static String englishSeries[] = {
            "The Boys","The Lord of the Rings The Rings of Power","Reacher","Upload","Good Omens",
            "Jack Ryan","The Marvelous Mrs Maisel","Fleabag","The Man in the High Castle",
            "Bosch","Hunters","Carnival Row","The Wheel of Time","Invincible",
            "The Expanse","Homecoming","Modern Love","Outer Range","Citadel",
            "Gen V","Clarksons Farm","The Grand Tour","Vikings",
            "Mr Robot","House","Suits","The Office","Two and a Half Men",
            "How I Met Your Mother","Sherlock"
        };

        static String teluguSeries[] = {
            "Modern Love Hyderabad","Unheard","Newsense","The Family Man Telugu","Panchayat Telugu",
            "Suzhal Telugu","Mirzapur Telugu","Farzi Telugu","Made in Heaven Telugu","Breathe Telugu",
            "Bandish Bandits Telugu","Inside Edge Telugu","Poacher Telugu","Mumbai Diaries Telugu",
            "The Village Telugu","Vella Raja Telugu","Time Enna Boss Telugu","Citadel Honey Bunny Telugu",
            "Dahaad Telugu","Jubilee Telugu","Paatal Lok Telugu","Hostel Daze Telugu",
            "Four More Shots Telugu","Pushpavalli Telugu","Laakhon Mein Ek Telugu",
            "Comicstaan Telugu","One Mic Stand Telugu","LOL Hasse Toh Phasse Telugu",
            "Mumbai Diaries 26 11 Telugu","Rangbaaz Telugu"
        };

        static String tamilSeries[] = {
            "Suzhal The Vortex","Modern Love Chennai","The Village","Vella Raja","Time Enna Boss",
            "Mirzapur Tamil","The Family Man Tamil","Farzi Tamil","Made in Heaven Tamil",
            "Breathe Tamil","Bandish Bandits Tamil","Inside Edge Tamil","Poacher Tamil",
            "Mumbai Diaries Tamil","Panchayat Tamil","Dahaad Tamil","Jubilee Tamil",
            "Paatal Lok Tamil","Hostel Daze Tamil","Four More Shots Tamil",
            "Pushpavalli Tamil","Laakhon Mein Ek Tamil","Comicstaan Tamil",
            "One Mic Stand Tamil","LOL Hasse Toh Phasse Tamil",
            "Citadel Honey Bunny Tamil","Gen V Tamil","The Boys Tamil",
            "Reacher Tamil","Upload Tamil"
        };

        static String malayalamSeries[] = {
            "Modern Love Kochi","Breathe","Mumbai Diaries","Poacher","The Family Man Malayalam",
            "Mirzapur Malayalam","Farzi Malayalam","Made in Heaven Malayalam",
            "Bandish Bandits Malayalam","Inside Edge Malayalam","Panchayat Malayalam",
            "Suzhal Malayalam","The Village Malayalam","Vella Raja Malayalam",
            "Time Enna Boss Malayalam","Dahaad Malayalam","Jubilee Malayalam",
            "Paatal Lok Malayalam","Hostel Daze Malayalam","Four More Shots Malayalam",
            "Pushpavalli Malayalam","Laakhon Mein Ek Malayalam",
            "Comicstaan Malayalam","One Mic Stand Malayalam",
            "LOL Hasse Toh Phasse Malayalam","Citadel Honey Bunny Malayalam",
            "Gen V Malayalam","The Boys Malayalam","Reacher Malayalam","Upload Malayalam"
        };

        static String hindiSeries[] = {
            "Mirzapur","The Family Man","Panchayat","Made in Heaven","Farzi",
            "Breathe Into the Shadows","Bandish Bandits","Inside Edge","Paatal Lok",
            "Dahaad","Jubilee","Hostel Daze","Four More Shots Please",
            "Pushpavalli","Laakhon Mein Ek","Comicstaan","One Mic Stand",
            "LOL Hasse Toh Phasse","Mumbai Diaries 26 11","Poacher",
            "The Village Hindi","Suzhal Hindi","Citadel Honey Bunny",
            "Gen V Hindi","The Boys Hindi","Reacher Hindi",
            "Upload Hindi","Modern Love Mumbai","Rangbaaz",
            "Guilty Minds"
        };

    public static void main(String[] args) {
		
		

       /* String ottName = "Amazon Prime";

        String seriesLanguage[] = {"Kannada", "English", "Telugu", "Tamil", "Malayalam", "Hindi"};

        String kannadaSeries[] = {
            "Humble Politician Nograj","Loose Connection","Gultoo","Honeymoon","By Mistake",
            "Family Pack","Aani Maani","Kirik Party Series","Love Mocktail Series","Dia Series",
            "Avane Srimannarayana Series","Operation Alamelamma Series","Rama Rama Re Series",
            "U Turn Kannada Series","Kavaludaari Series","Bell Bottom Series","Mayabazar 2016 Series",
            "Sarkari Hi Pra Shaale Series","Ondu Motteya Kathe Series","Godhi Banna Sadharana Mykattu Series",
            "Chamak Series","KGF Chapter Series","Yuvarathnaa Series","Roberrt Series",
            "Raajakumara Series","Tagaru Series","Kotigobba Series","Vikrant Rona Series",
            "James Series","777 Charlie Series"
        };

        String englishSeries[] = {
            "The Boys","The Lord of the Rings The Rings of Power","Reacher","Upload","Good Omens",
            "Jack Ryan","The Marvelous Mrs Maisel","Fleabag","The Man in the High Castle",
            "Bosch","Hunters","Carnival Row","The Wheel of Time","Invincible",
            "The Expanse","Homecoming","Modern Love","Outer Range","Citadel",
            "Gen V","Clarksons Farm","The Grand Tour","Vikings",
            "Mr Robot","House","Suits","The Office","Two and a Half Men",
            "How I Met Your Mother","Sherlock"
        };

        String teluguSeries[] = {
            "Modern Love Hyderabad","Unheard","Newsense","The Family Man Telugu","Panchayat Telugu",
            "Suzhal Telugu","Mirzapur Telugu","Farzi Telugu","Made in Heaven Telugu","Breathe Telugu",
            "Bandish Bandits Telugu","Inside Edge Telugu","Poacher Telugu","Mumbai Diaries Telugu",
            "The Village Telugu","Vella Raja Telugu","Time Enna Boss Telugu","Citadel Honey Bunny Telugu",
            "Dahaad Telugu","Jubilee Telugu","Paatal Lok Telugu","Hostel Daze Telugu",
            "Four More Shots Telugu","Pushpavalli Telugu","Laakhon Mein Ek Telugu",
            "Comicstaan Telugu","One Mic Stand Telugu","LOL Hasse Toh Phasse Telugu",
            "Mumbai Diaries 26 11 Telugu","Rangbaaz Telugu"
        };

        String tamilSeries[] = {
            "Suzhal The Vortex","Modern Love Chennai","The Village","Vella Raja","Time Enna Boss",
            "Mirzapur Tamil","The Family Man Tamil","Farzi Tamil","Made in Heaven Tamil",
            "Breathe Tamil","Bandish Bandits Tamil","Inside Edge Tamil","Poacher Tamil",
            "Mumbai Diaries Tamil","Panchayat Tamil","Dahaad Tamil","Jubilee Tamil",
            "Paatal Lok Tamil","Hostel Daze Tamil","Four More Shots Tamil",
            "Pushpavalli Tamil","Laakhon Mein Ek Tamil","Comicstaan Tamil",
            "One Mic Stand Tamil","LOL Hasse Toh Phasse Tamil",
            "Citadel Honey Bunny Tamil","Gen V Tamil","The Boys Tamil",
            "Reacher Tamil","Upload Tamil"
        };

        String malayalamSeries[] = {
            "Modern Love Kochi","Breathe","Mumbai Diaries","Poacher","The Family Man Malayalam",
            "Mirzapur Malayalam","Farzi Malayalam","Made in Heaven Malayalam",
            "Bandish Bandits Malayalam","Inside Edge Malayalam","Panchayat Malayalam",
            "Suzhal Malayalam","The Village Malayalam","Vella Raja Malayalam",
            "Time Enna Boss Malayalam","Dahaad Malayalam","Jubilee Malayalam",
            "Paatal Lok Malayalam","Hostel Daze Malayalam","Four More Shots Malayalam",
            "Pushpavalli Malayalam","Laakhon Mein Ek Malayalam",
            "Comicstaan Malayalam","One Mic Stand Malayalam",
            "LOL Hasse Toh Phasse Malayalam","Citadel Honey Bunny Malayalam",
            "Gen V Malayalam","The Boys Malayalam","Reacher Malayalam","Upload Malayalam"
        };

        String hindiSeries[] = {
            "Mirzapur","The Family Man","Panchayat","Made in Heaven","Farzi",
            "Breathe Into the Shadows","Bandish Bandits","Inside Edge","Paatal Lok",
            "Dahaad","Jubilee","Hostel Daze","Four More Shots Please",
            "Pushpavalli","Laakhon Mein Ek","Comicstaan","One Mic Stand",
            "LOL Hasse Toh Phasse","Mumbai Diaries 26 11","Poacher",
            "The Village Hindi","Suzhal Hindi","Citadel Honey Bunny",
            "Gen V Hindi","The Boys Hindi","Reacher Hindi",
            "Upload Hindi","Modern Love Mumbai","Rangbaaz",
            "Guilty Minds"
        };

        System.out.println("Welcome to " + ottName);
      

        System.out.println(seriesLanguage[0]);
        System.out.println(seriesLanguage[1]);
        System.out.println(seriesLanguage[2]);
        System.out.println(seriesLanguage[3]);
        System.out.println(seriesLanguage[4]);
        System.out.println(seriesLanguage[5]);

        /*(System.out.println(kannadaSeries[0]);
        System.out.println(kannadaSeries[1]);
        System.out.println(kannadaSeries[2]);
        System.out.println(kannadaSeries[3]);
        System.out.println(kannadaSeries[4]);
        System.out.println(kannadaSeries[5]);
        System.out.println(kannadaSeries[6]);
        System.out.println(kannadaSeries[7]);
        System.out.println(kannadaSeries[8]);
        System.out.println(kannadaSeries[9]);
        System.out.println(kannadaSeries[10]);
        System.out.println(kannadaSeries[11]);
        System.out.println(kannadaSeries[12]);
        System.out.println(kannadaSeries[13]);
        System.out.println(kannadaSeries[14]);
        System.out.println(kannadaSeries[15]);
        System.out.println(kannadaSeries[16]);
        System.out.println(kannadaSeries[17]);
        System.out.println(kannadaSeries[18]);
        System.out.println(kannadaSeries[19]);
        System.out.println(kannadaSeries[20]);
        System.out.println(kannadaSeries[21]);
        System.out.println(kannadaSeries[22]);
        System.out.println(kannadaSeries[23]);
        System.out.println(kannadaSeries[24]);
        System.out.println(kannadaSeries[25]);
        System.out.println(kannadaSeries[26]);
        System.out.println(kannadaSeries[27]);
        System.out.println(kannadaSeries[28]);
        System.out.println(kannadaSeries[29]);

        System.out.println(englishSeries[0]);
        System.out.println(englishSeries[1]);
        System.out.println(englishSeries[2]);
        System.out.println(englishSeries[3]);
        System.out.println(englishSeries[4]);
        System.out.println(englishSeries[5]);
        System.out.println(englishSeries[6]);
        System.out.println(englishSeries[7]);
        System.out.println(englishSeries[8]);
        System.out.println(englishSeries[9]);
        System.out.println(englishSeries[10]);
        System.out.println(englishSeries[11]);
        System.out.println(englishSeries[12]);
        System.out.println(englishSeries[13]);
        System.out.println(englishSeries[14]);
        System.out.println(englishSeries[15]);
        System.out.println(englishSeries[16]);
        System.out.println(englishSeries[17]);
        System.out.println(englishSeries[18]);
        System.out.println(englishSeries[19]);
        System.out.println(englishSeries[20]);
        System.out.println(englishSeries[21]);
        System.out.println(englishSeries[22]);
        System.out.println(englishSeries[23]);
        System.out.println(englishSeries[24]);
        System.out.println(englishSeries[25]);
        System.out.println(englishSeries[26]);
        System.out.println(englishSeries[27]);
        System.out.println(englishSeries[28]);
        System.out.println(englishSeries[29]);
		
		System.out.println(teluguSeries[0]);
        System.out.println(teluguSeries[1]);
        System.out.println(teluguSeries[2]);
        System.out.println(teluguSeries[3]);
        System.out.println(teluguSeries[4]);
        System.out.println(teluguSeries[5]);
        System.out.println(teluguSeries[6]);
        System.out.println(teluguSeries[7]);
        System.out.println(teluguSeries[8]);
        System.out.println(teluguSeries[9]);
        System.out.println(teluguSeries[10]);
        System.out.println(teluguSeries[11]);
        System.out.println(teluguSeries[12]);
        System.out.println(teluguSeries[13]);
        System.out.println(teluguSeries[14]);
        System.out.println(teluguSeries[15]);
        System.out.println(teluguSeries[16]);
        System.out.println(teluguSeries[17]);
        System.out.println(teluguSeries[18]);
        System.out.println(teluguSeries[19]);
        System.out.println(teluguSeries[20]);
		System.out.println(teluguSeries[21]);
		System.out.println(teluguSeries[22]);
		System.out.println(teluguSeries[23]);
		System.out.println(teluguSeries[24]);
		System.out.println(teluguSeries[25]);
		System.out.println(teluguSeries[26]);
		System.out.println(teluguSeries[27]);
		System.out.println(teluguSeries[28]);
		System.out.println(teluguSeries[29]);
		
		System.out.println(tamilSeries[0]);
		System.out.println(tamilSeries[1]);
		System.out.println(tamilSeries[2]);
		System.out.println(tamilSeries[3]);
		System.out.println(tamilSeries[4]);
		System.out.println(tamilSeries[5]);
		System.out.println(tamilSeries[6]);
		System.out.println(tamilSeries[7]);
		System.out.println(tamilSeries[8]);
		System.out.println(tamilSeries[9]);
		System.out.println(tamilSeries[10]);
		System.out.println(tamilSeries[11]);
		System.out.println(tamilSeries[12]);
		System.out.println(tamilSeries[13]);
		System.out.println(tamilSeries[14]);
		System.out.println(tamilSeries[15]);
		System.out.println(tamilSeries[16]);
		System.out.println(tamilSeries[17]);
		System.out.println(tamilSeries[18]);
		System.out.println(tamilSeries[19]);
		System.out.println(tamilSeries[20]);
		System.out.println(tamilSeries[21]);
		System.out.println(tamilSeries[22]);
		System.out.println(tamilSeries[23]);
		System.out.println(tamilSeries[24]);
		System.out.println(tamilSeries[25]);
		System.out.println(tamilSeries[26]);
		System.out.println(tamilSeries[27]);
		System.out.println(tamilSeries[28]);
		System.out.println(tamilSeries[29]);


		System.out.println(malayalamSeries[0]);
System.out.println(malayalamSeries[1]);
System.out.println(malayalamSeries[2]);
System.out.println(malayalamSeries[3]);
System.out.println(malayalamSeries[4]);
System.out.println(malayalamSeries[5]);
System.out.println(malayalamSeries[6]);
System.out.println(malayalamSeries[7]);
System.out.println(malayalamSeries[8]);
System.out.println(malayalamSeries[9]);
System.out.println(malayalamSeries[10]);
System.out.println(malayalamSeries[11]);
System.out.println(malayalamSeries[12]);
System.out.println(malayalamSeries[13]);
System.out.println(malayalamSeries[14]);
System.out.println(malayalamSeries[15]);
System.out.println(malayalamSeries[16]);
System.out.println(malayalamSeries[17]);
System.out.println(malayalamSeries[18]);
System.out.println(malayalamSeries[19]);
System.out.println(malayalamSeries[20]);
System.out.println(malayalamSeries[21]);
System.out.println(malayalamSeries[22]);
System.out.println(malayalamSeries[23]);
System.out.println(malayalamSeries[24]);
System.out.println(malayalamSeries[25]);
System.out.println(malayalamSeries[26]);
System.out.println(malayalamSeries[27]);
System.out.println(malayalamSeries[28]);
System.out.println(malayalamSeries[29]);

System.out.println(hindiSeries[0]);
System.out.println(hindiSeries[1]);
System.out.println(hindiSeries[2]);
System.out.println(hindiSeries[3]);
System.out.println(hindiSeries[4]);
System.out.println(hindiSeries[5]);
System.out.println(hindiSeries[6]);
System.out.println(hindiSeries[7]);
System.out.println(hindiSeries[8]);
System.out.println(hindiSeries[9]);
System.out.println(hindiSeries[10]);
System.out.println(hindiSeries[11]);
System.out.println(hindiSeries[12]);
System.out.println(hindiSeries[13]);
System.out.println(hindiSeries[14]);
System.out.println(hindiSeries[15]);
System.out.println(hindiSeries[16]);
System.out.println(hindiSeries[17]);
System.out.println(hindiSeries[18]);
System.out.println(hindiSeries[19]);
System.out.println(hindiSeries[20]);
System.out.println(hindiSeries[21]);
System.out.println(hindiSeries[22]);
System.out.println(hindiSeries[23]);
System.out.println(hindiSeries[24]);
System.out.println(hindiSeries[25]);
System.out.println(hindiSeries[26]);
System.out.println(hindiSeries[27]);
System.out.println(hindiSeries[28]);
System.out.println(hindiSeries[29]);

       String kannadaOne = kannadaSeries[0]; System.out.println(kannadaOne);
        String kannadaTwo = kannadaSeries[1]; System.out.println(kannadaTwo);
        String kannadaThree = kannadaSeries[2]; System.out.println(kannadaThree);
        String kannadaFour = kannadaSeries[3]; System.out.println(kannadaFour);
        String kannadaFive = kannadaSeries[4]; System.out.println(kannadaFive);
        String kannadaSix = kannadaSeries[5]; System.out.println(kannadaSix);
        String kannadaSeven = kannadaSeries[6]; System.out.println(kannadaSeven);
        String kannadaEight = kannadaSeries[7]; System.out.println(kannadaEight);
        String kannadaNine = kannadaSeries[8]; System.out.println(kannadaNine);
        String kannadaTen = kannadaSeries[9]; System.out.println(kannadaTen);
        String kannadaEleven = kannadaSeries[10]; System.out.println(kannadaEleven);
        String kannadaTwelve = kannadaSeries[11]; System.out.println(kannadaTwelve);
        String kannadaThirteen = kannadaSeries[12]; System.out.println(kannadaThirteen);
        String kannadaFourteen = kannadaSeries[13]; System.out.println(kannadaFourteen);
        String kannadaFifteen = kannadaSeries[14]; System.out.println(kannadaFifteen);
        String kannadaSixteen = kannadaSeries[15]; System.out.println(kannadaSixteen);
        String kannadaSeventeen = kannadaSeries[16]; System.out.println(kannadaSeventeen);
        String kannadaEighteen = kannadaSeries[17]; System.out.println(kannadaEighteen);
        String kannadaNineteen = kannadaSeries[18]; System.out.println(kannadaNineteen);
        String kannadaTwenty = kannadaSeries[19]; System.out.println(kannadaTwenty);
        String kannadaTwentyOne = kannadaSeries[20]; System.out.println(kannadaTwentyOne);
        String kannadaTwentyTwo = kannadaSeries[21]; System.out.println(kannadaTwentyTwo);
        String kannadaTwentyThree = kannadaSeries[22]; System.out.println(kannadaTwentyThree);
        String kannadaTwentyFour = kannadaSeries[23]; System.out.println(kannadaTwentyFour);
        String kannadaTwentyFive = kannadaSeries[24]; System.out.println(kannadaTwentyFive);
        String kannadaTwentySix = kannadaSeries[25]; System.out.println(kannadaTwentySix);
        String kannadaTwentySeven = kannadaSeries[26]; System.out.println(kannadaTwentySeven);
        String kannadaTwentyEight = kannadaSeries[27]; System.out.println(kannadaTwentyEight);
        String kannadaTwentyNine = kannadaSeries[28]; System.out.println(kannadaTwentyNine);
        String kannadaThirty = kannadaSeries[29]; System.out.println(kannadaThirty);

        // English Series
        String englishOne = englishSeries[0]; System.out.println(englishOne);
        String englishTwo = englishSeries[1]; System.out.println(englishTwo);
        String englishThree = englishSeries[2]; System.out.println(englishThree);
        String englishFour = englishSeries[3]; System.out.println(englishFour);
        String englishFive = englishSeries[4]; System.out.println(englishFive);
        String englishSix = englishSeries[5]; System.out.println(englishSix);
        String englishSeven = englishSeries[6]; System.out.println(englishSeven);
        String englishEight = englishSeries[7]; System.out.println(englishEight);
        String englishNine = englishSeries[8]; System.out.println(englishNine);
        String englishTen = englishSeries[9]; System.out.println(englishTen);
        String englishEleven = englishSeries[10]; System.out.println(englishEleven);
        String englishTwelve = englishSeries[11]; System.out.println(englishTwelve);
        String englishThirteen = englishSeries[12]; System.out.println(englishThirteen);
        String englishFourteen = englishSeries[13]; System.out.println(englishFourteen);
        String englishFifteen = englishSeries[14]; System.out.println(englishFifteen);
        String englishSixteen = englishSeries[15]; System.out.println(englishSixteen);
        String englishSeventeen = englishSeries[16]; System.out.println(englishSeventeen);
        String englishEighteen = englishSeries[17]; System.out.println(englishEighteen);
        String englishNineteen = englishSeries[18]; System.out.println(englishNineteen);
        String englishTwenty = englishSeries[19]; System.out.println(englishTwenty);
        String englishTwentyOne = englishSeries[20]; System.out.println(englishTwentyOne);
        String englishTwentyTwo = englishSeries[21]; System.out.println(englishTwentyTwo);
        String englishTwentyThree = englishSeries[22]; System.out.println(englishTwentyThree);
        String englishTwentyFour = englishSeries[23]; System.out.println(englishTwentyFour);
        String englishTwentyFive = englishSeries[24]; System.out.println(englishTwentyFive);
        String englishTwentySix = englishSeries[25]; System.out.println(englishTwentySix);
        String englishTwentySeven = englishSeries[26]; System.out.println(englishTwentySeven);
        String englishTwentyEight = englishSeries[27]; System.out.println(englishTwentyEight);
        String englishTwentyNine = englishSeries[28]; System.out.println(englishTwentyNine);
        String englishThirty = englishSeries[29]; System.out.println(englishThirty);

        // Telugu Series
        String teluguOne = teluguSeries[0]; System.out.println(teluguOne);
        String teluguTwo = teluguSeries[1]; System.out.println(teluguTwo);
        String teluguThree = teluguSeries[2]; System.out.println(teluguThree);
        String teluguFour = teluguSeries[3]; System.out.println(teluguFour);
        String teluguFive = teluguSeries[4]; System.out.println(teluguFive);
        String teluguSix = teluguSeries[5]; System.out.println(teluguSix);
        String teluguSeven = teluguSeries[6]; System.out.println(teluguSeven);
        String teluguEight = teluguSeries[7]; System.out.println(teluguEight);
        String teluguNine = teluguSeries[8]; System.out.println(teluguNine);
        String teluguTen = teluguSeries[9]; System.out.println(teluguTen);
        String teluguEleven = teluguSeries[10]; System.out.println(teluguEleven);
        String teluguTwelve = teluguSeries[11]; System.out.println(teluguTwelve);
        String teluguThirteen = teluguSeries[12]; System.out.println(teluguThirteen);
        String teluguFourteen = teluguSeries[13]; System.out.println(teluguFourteen);
        String teluguFifteen = teluguSeries[14]; System.out.println(teluguFifteen);
        String teluguSixteen = teluguSeries[15]; System.out.println(teluguSixteen);
        String teluguSeventeen = teluguSeries[16]; System.out.println(teluguSeventeen);
        String teluguEighteen = teluguSeries[17]; System.out.println(teluguEighteen);
        String teluguNineteen = teluguSeries[18]; System.out.println(teluguNineteen);
        String teluguTwenty = teluguSeries[19]; System.out.println(teluguTwenty);
        String teluguTwentyOne = teluguSeries[20]; System.out.println(teluguTwentyOne);
        String teluguTwentyTwo = teluguSeries[21]; System.out.println(teluguTwentyTwo);
        String teluguTwentyThree = teluguSeries[22]; System.out.println(teluguTwentyThree);
        String teluguTwentyFour = teluguSeries[23]; System.out.println(teluguTwentyFour);
        String teluguTwentyFive = teluguSeries[24]; System.out.println(teluguTwentyFive);
        String teluguTwentySix = teluguSeries[25]; System.out.println(teluguTwentySix);
        String teluguTwentySeven = teluguSeries[26]; System.out.println(teluguTwentySeven);
        String teluguTwentyEight = teluguSeries[27]; System.out.println(teluguTwentyEight);
        String teluguTwentyNine = teluguSeries[28]; System.out.println(teluguTwentyNine);
        String teluguThirty = teluguSeries[29]; System.out.println(teluguThirty);

        // Tamil Series
        String tamilOne = tamilSeries[0]; System.out.println(tamilOne);
        String tamilTwo = tamilSeries[1]; System.out.println(tamilTwo);
        String tamilThree = tamilSeries[2]; System.out.println(tamilThree);
        String tamilFour = tamilSeries[3]; System.out.println(tamilFour);
        String tamilFive = tamilSeries[4]; System.out.println(tamilFive);
        String tamilSix = tamilSeries[5]; System.out.println(tamilSix);
        String tamilSeven = tamilSeries[6]; System.out.println(tamilSeven);
        String tamilEight = tamilSeries[7]; System.out.println(tamilEight);
        String tamilNine = tamilSeries[8]; System.out.println(tamilNine);
        String tamilTen = tamilSeries[9]; System.out.println(tamilTen);
        String tamilEleven = tamilSeries[10]; System.out.println(tamilEleven);
        String tamilTwelve = tamilSeries[11]; System.out.println(tamilTwelve);
        String tamilThirteen = tamilSeries[12]; System.out.println(tamilThirteen);
        String tamilFourteen = tamilSeries[13]; System.out.println(tamilFourteen);
        String tamilFifteen = tamilSeries[14]; System.out.println(tamilFifteen);
        String tamilSixteen = tamilSeries[15]; System.out.println(tamilSixteen);
        String tamilSeventeen = tamilSeries[16]; System.out.println(tamilSeventeen);
        String tamilEighteen = tamilSeries[17]; System.out.println(tamilEighteen);
        String tamilNineteen = tamilSeries[18]; System.out.println(tamilNineteen);
        String tamilTwenty = tamilSeries[19]; System.out.println(tamilTwenty);
        String tamilTwentyOne = tamilSeries[20]; System.out.println(tamilTwentyOne);
        String tamilTwentyTwo = tamilSeries[21]; System.out.println(tamilTwentyTwo);
        String tamilTwentyThree = tamilSeries[22]; System.out.println(tamilTwentyThree);
        String tamilTwentyFour = tamilSeries[23]; System.out.println(tamilTwentyFour);
        String tamilTwentyFive = tamilSeries[24]; System.out.println(tamilTwentyFive);
        String tamilTwentySix = tamilSeries[25]; System.out.println(tamilTwentySix);
        String tamilTwentySeven = tamilSeries[26]; System.out.println(tamilTwentySeven);
        String tamilTwentyEight = tamilSeries[27]; System.out.println(tamilTwentyEight);
        String tamilTwentyNine = tamilSeries[28]; System.out.println(tamilTwentyNine);
        String tamilThirty = tamilSeries[29]; System.out.println(tamilThirty);

        // Malayalam Series
        String malayalamOne = malayalamSeries[0]; System.out.println(malayalamOne);
        String malayalamTwo = malayalamSeries[1]; System.out.println(malayalamTwo);
        String malayalamThree = malayalamSeries[2]; System.out.println(malayalamThree);
        String malayalamFour = malayalamSeries[3]; System.out.println(malayalamFour);
        String malayalamFive = malayalamSeries[4]; System.out.println(malayalamFive);
        String malayalamSix = malayalamSeries[5]; System.out.println(malayalamSix);
        String malayalamSeven = malayalamSeries[6]; System.out.println(malayalamSeven);
        String malayalamEight = malayalamSeries[7]; System.out.println(malayalamEight);
        String malayalamNine = malayalamSeries[8]; System.out.println(malayalamNine);
        String malayalamTen = malayalamSeries[9]; System.out.println(malayalamTen);
        String malayalamEleven = malayalamSeries[10]; System.out.println(malayalamEleven);
        String malayalamTwelve = malayalamSeries[11]; System.out.println(malayalamTwelve);
        String malayalamThirteen = malayalamSeries[12]; System.out.println(malayalamThirteen);
        String malayalamFourteen = malayalamSeries[13]; System.out.println(malayalamFourteen);
        String malayalamFifteen = malayalamSeries[14]; System.out.println(malayalamFifteen);
        String malayalamSixteen = malayalamSeries[15]; System.out.println(malayalamSixteen);
        String malayalamSeventeen = malayalamSeries[16]; System.out.println(malayalamSeventeen);
        String malayalamEighteen = malayalamSeries[17]; System.out.println(malayalamEighteen);
        String malayalamNineteen = malayalamSeries[18]; System.out.println(malayalamNineteen);
        String malayalamTwenty = malayalamSeries[19]; System.out.println(malayalamTwenty);
        String malayalamTwentyOne = malayalamSeries[20]; System.out.println(malayalamTwentyOne);
        String malayalamTwentyTwo = malayalamSeries[21]; System.out.println(malayalamTwentyTwo);
        String malayalamTwentyThree = malayalamSeries[22]; System.out.println(malayalamTwentyThree);
        String malayalamTwentyFour = malayalamSeries[23]; System.out.println(malayalamTwentyFour);
        String malayalamTwentyFive = malayalamSeries[24]; System.out.println(malayalamTwentyFive);
        String malayalamTwentySix = malayalamSeries[25]; System.out.println(malayalamTwentySix);
        String malayalamTwentySeven = malayalamSeries[26]; System.out.println(malayalamTwentySeven);
        String malayalamTwentyEight = malayalamSeries[27]; System.out.println(malayalamTwentyEight);
        String malayalamTwentyNine = malayalamSeries[28]; System.out.println(malayalamTwentyNine);
        String malayalamThirty = malayalamSeries[29]; System.out.println(malayalamThirty);

        // Hindi Series
        String hindiOne = hindiSeries[0]; System.out.println(hindiOne);
        String hindiTwo = hindiSeries[1]; System.out.println(hindiTwo);
        String hindiThree = hindiSeries[2]; System.out.println(hindiThree);
        String hindiFour = hindiSeries[3]; System.out.println(hindiFour);
        String hindiFive = hindiSeries[4]; System.out.println(hindiFive);
        String hindiSix = hindiSeries[5]; System.out.println(hindiSix);
        String hindiSeven = hindiSeries[6]; System.out.println(hindiSeven);
        String hindiEight = hindiSeries[7]; System.out.println(hindiEight);
        String hindiNine = hindiSeries[8]; System.out.println(hindiNine);
        String hindiTen = hindiSeries[9]; System.out.println(hindiTen);
        String hindiEleven = hindiSeries[10]; System.out.println(hindiEleven);
        String hindiTwelve = hindiSeries[11]; System.out.println(hindiTwelve);
        String hindiThirteen = hindiSeries[12]; System.out.println(hindiThirteen);
        String hindiFourteen = hindiSeries[13]; System.out.println(hindiFourteen);
        String hindiFifteen = hindiSeries[14]; System.out.println(hindiFifteen);
        String hindiSixteen = hindiSeries[15]; System.out.println(hindiSixteen);
        String hindiSeventeen = hindiSeries[16]; System.out.println(hindiSeventeen);
        String hindiEighteen = hindiSeries[17]; System.out.println(hindiEighteen);
        String hindiNineteen = hindiSeries[18]; System.out.println(hindiNineteen);
        String hindiTwenty = hindiSeries[19]; System.out.println(hindiTwenty);
        String hindiTwentyOne = hindiSeries[20]; System.out.println(hindiTwentyOne);
        String hindiTwentyTwo = hindiSeries[21]; System.out.println(hindiTwentyTwo);
        String hindiTwentyThree = hindiSeries[22]; System.out.println(hindiTwentyThree);
        String hindiTwentyFour = hindiSeries[23]; System.out.println(hindiTwentyFour);
        String hindiTwentyFive = hindiSeries[24]; System.out.println(hindiTwentyFive);
        String hindiTwentySix = hindiSeries[25]; System.out.println(hindiTwentySix);
        String hindiTwentySeven = hindiSeries[26]; System.out.println(hindiTwentySeven);
        String hindiTwentyEight = hindiSeries[27]; System.out.println(hindiTwentyEight);
        String hindiTwentyNine = hindiSeries[28]; System.out.println(hindiTwentyNine);
        String hindiThirty = hindiSeries[29]; System.out.println(hindiThirty);	
String kannadaOne = "Humble Politician Nograj";
String kannadaTwo = "Loose Connection";
String kannadaThree = "Gultoo";
String kannadaFour = "Honeymoon";
String kannadaFive = "By Mistake";
String kannadaSix = "Family Pack";
String kannadaSeven = "Aani Maani";
String kannadaEight = "Kirik Party Series";
String kannadaNine = "Love Mocktail Series";
String kannadaTen = "Dia Series";
String kannadaEleven = "Avane Srimannarayana Series";
String kannadaTwelve = "Operation Alamelamma Series";
String kannadaThirteen = "Rama Rama Re Series";
String kannadaFourteen = "U Turn Kannada Series";
String kannadaFifteen = "Kavaludaari Series";
String kannadaSixteen = "Bell Bottom Series";
String kannadaSeventeen = "Mayabazar 2016 Series";
String kannadaEighteen = "Sarkari Hi Pra Shaale Series";
String kannadaNineteen = "Ondu Motteya Kathe Series";
String kannadaTwenty = "Godhi Banna Sadharana Mykattu Series";
String kannadaTwentyOne = "Chamak Series";
String kannadaTwentyTwo = "KGF Chapter Series";
String kannadaTwentyThree = "Yuvarathnaa Series";
String kannadaTwentyFour = "Roberrt Series";
String kannadaTwentyFive = "Raajakumara Series";
String kannadaTwentySix = "Tagaru Series";
String kannadaTwentySeven = "Kotigobba Series";
String kannadaTwentyEight = "Vikrant Rona Series";
String kannadaTwentyNine = "James Series";
String kannadaThirty = "777 Charlie Series";

String englishOne = "The Boys";
String englishTwo = "The Lord of the Rings The Rings of Power";
String englishThree = "Reacher";
String englishFour = "Upload";
String englishFive = "Good Omens";
String englishSix = "Jack Ryan";
String englishSeven = "The Marvelous Mrs Maisel";
String englishEight = "Fleabag";
String englishNine = "The Man in the High Castle";
String englishTen = "Bosch";
String englishEleven = "Hunters";
String englishTwelve = "Carnival Row";
String englishThirteen = "The Wheel of Time";
String englishFourteen = "Invincible";
String englishFifteen = "The Expanse";
String englishSixteen = "Homecoming";
String englishSeventeen = "Modern Love";
String englishEighteen = "Outer Range";
String englishNineteen = "Citadel";
String englishTwenty = "Gen V";
String englishTwentyOne = "Clarksons Farm";
String englishTwentyTwo = "The Grand Tour";
String englishTwentyThree = "Vikings";
String englishTwentyFour = "Mr Robot";
String englishTwentyFive = "House";
String englishTwentySix = "Suits";
String englishTwentySeven = "The Office";
String englishTwentyEight = "Two and a Half Men";
String englishTwentyNine = "How I Met Your Mother";
String englishThirty = "Sherlock";

String teluguOne = "Modern Love Hyderabad";
String teluguTwo = "Unheard";
String teluguThree = "Newsense";
String teluguFour = "The Family Man Telugu";
String teluguFive = "Panchayat Telugu";
String teluguSix = "Suzhal Telugu";
String teluguSeven = "Mirzapur Telugu";
String teluguEight = "Farzi Telugu";
String teluguNine = "Made in Heaven Telugu";
String teluguTen = "Breathe Telugu";
String teluguEleven = "Bandish Bandits Telugu";
String teluguTwelve = "Inside Edge Telugu";
String teluguThirteen = "Poacher Telugu";
String teluguFourteen = "Mumbai Diaries Telugu";
String teluguFifteen = "The Village Telugu";
String teluguSixteen = "Vella Raja Telugu";
String teluguSeventeen = "Time Enna Boss Telugu";
String teluguEighteen = "Citadel Honey Bunny Telugu";
String teluguNineteen = "Dahaad Telugu";
String teluguTwenty = "Jubilee Telugu";
String teluguTwentyOne = "Paatal Lok Telugu";
String teluguTwentyTwo = "Hostel Daze Telugu";
String teluguTwentyThree = "Four More Shots Telugu";
String teluguTwentyFour = "Pushpavalli Telugu";
String teluguTwentyFive = "Laakhon Mein Ek Telugu";
String teluguTwentySix = "Comicstaan Telugu";
String teluguTwentySeven = "One Mic Stand Telugu";
String teluguTwentyEight = "LOL Hasse Toh Phasse Telugu";
String teluguTwentyNine = "Mumbai Diaries 26 11 Telugu";
String teluguThirty = "Rangbaaz Telugu";

String tamilOne = "Suzhal The Vortex";
String tamilTwo = "Modern Love Chennai";
String tamilThree = "The Village";
String tamilFour = "Vella Raja";
String tamilFive = "Time Enna Boss";
String tamilSix = "Mirzapur Tamil";
String tamilSeven = "The Family Man Tamil";
String tamilEight = "Farzi Tamil";
String tamilNine = "Made in Heaven Tamil";
String tamilTen = "Breathe Tamil";
String tamilEleven = "Bandish Bandits Tamil";
String tamilTwelve = "Inside Edge Tamil";
String tamilThirteen = "Poacher Tamil";
String tamilFourteen = "Mumbai Diaries Tamil";
String tamilFifteen = "Panchayat Tamil";
String tamilSixteen = "Dahaad Tamil";
String tamilSeventeen = "Jubilee Tamil";
String tamilEighteen = "Paatal Lok Tamil";
String tamilNineteen = "Hostel Daze Tamil";
String tamilTwenty = "Four More Shots Tamil";
String tamilTwentyOne = "Pushpavalli Tamil";
String tamilTwentyTwo = "Laakhon Mein Ek Tamil";
String tamilTwentyThree = "Comicstaan Tamil";
String tamilTwentyFour = "One Mic Stand Tamil";
String tamilTwentyFive = "LOL Hasse Toh Phasse Tamil";
String tamilTwentySix = "Citadel Honey Bunny Tamil";
String tamilTwentySeven = "Gen V Tamil";
String tamilTwentyEight = "The Boys Tamil";
String tamilTwentyNine = "Reacher Tamil";
String tamilThirty = "Upload Tamil";

String malayalamOne = "Modern Love Kochi";
String malayalamTwo = "Breathe";
String malayalamThree = "Mumbai Diaries";
String malayalamFour = "Poacher";
String malayalamFive = "The Family Man Malayalam";
String malayalamSix = "Mirzapur Malayalam";
String malayalamSeven = "Farzi Malayalam";
String malayalamEight = "Made in Heaven Malayalam";
String malayalamNine = "Bandish Bandits Malayalam";
String malayalamTen = "Inside Edge Malayalam";
String malayalamEleven = "Panchayat Malayalam";
String malayalamTwelve = "Suzhal Malayalam";
String malayalamThirteen = "The Village Malayalam";
String malayalamFourteen = "Vella Raja Malayalam";
String malayalamFifteen = "Time Enna Boss Malayalam";
String malayalamSixteen = "Dahaad Malayalam";
String malayalamSeventeen = "Jubilee Malayalam";
String malayalamEighteen = "Paatal Lok Malayalam";
String malayalamNineteen = "Hostel Daze Malayalam";
String malayalamTwenty = "Four More Shots Malayalam";
String malayalamTwentyOne = "Pushpavalli Malayalam";
String malayalamTwentyTwo = "Laakhon Mein Ek Malayalam";
String malayalamTwentyThree = "Comicstaan Malayalam";
String malayalamTwentyFour = "One Mic Stand Malayalam";
String malayalamTwentyFive = "LOL Hasse Toh Phasse Malayalam";
String malayalamTwentySix = "Citadel Honey Bunny Malayalam";
String malayalamTwentySeven = "Gen V Malayalam";
String malayalamTwentyEight = "The Boys Malayalam";
String malayalamTwentyNine = "Reacher Malayalam";
String malayalamThirty = "Upload Malayalam";

String hindiOne = "Mirzapur";
String hindiTwo = "The Family Man";
String hindiThree = "Panchayat";
String hindiFour = "Made in Heaven";
String hindiFive = "Farzi";
String hindiSix = "Breathe Into the Shadows";
String hindiSeven = "Bandish Bandits";
String hindiEight = "Inside Edge";
String hindiNine = "Paatal Lok";
String hindiTen = "Dahaad";
String hindiEleven = "Jubilee";
String hindiTwelve = "Hostel Daze";
String hindiThirteen = "Four More Shots Please";
String hindiFourteen = "Pushpavalli";
String hindiFifteen = "Laakhon Mein Ek";
String hindiSixteen = "Comicstaan";
String hindiSeventeen = "One Mic Stand";
String hindiEighteen = "LOL Hasse Toh Phasse";
String hindiNineteen = "Mumbai Diaries 26 11";
String hindiTwenty = "Poacher";
String hindiTwentyOne = "The Village Hindi";
String hindiTwentyTwo = "Suzhal Hindi";
String hindiTwentyThree = "Citadel Honey Bunny";
String hindiTwentyFour = "Gen V Hindi";
String hindiTwentyFive = "The Boys Hindi";
String hindiTwentySix = "Reacher Hindi";
String hindiTwentySeven = "Upload Hindi";
String hindiTwentyEight = "Modern Love Mumbai";
String hindiTwentyNine = "Rangbaaz";
String hindiThirty = "Guilty Minds";


String kannadaSeries[] = {
    kannadaOne, kannadaTwo, kannadaThree, kannadaFour, kannadaFive,
    kannadaSix, kannadaSeven, kannadaEight, kannadaNine, kannadaTen,
    kannadaEleven, kannadaTwelve, kannadaThirteen, kannadaFourteen, kannadaFifteen,
    kannadaSixteen, kannadaSeventeen, kannadaEighteen, kannadaNineteen, kannadaTwenty,
    kannadaTwentyOne, kannadaTwentyTwo, kannadaTwentyThree, kannadaTwentyFour, kannadaTwentyFive,
    kannadaTwentySix, kannadaTwentySeven, kannadaTwentyEight, kannadaTwentyNine, kannadaThirty
};

    for(String kaSeries : kannadaSeries)
		System.out.println(kaSeries);


String englishSeries[] = {
    englishOne, englishTwo, englishThree, englishFour, englishFive,
    englishSix, englishSeven, englishEight, englishNine, englishTen,
    englishEleven, englishTwelve, englishThirteen, englishFourteen, englishFifteen,
    englishSixteen, englishSeventeen, englishEighteen, englishNineteen, englishTwenty,
    englishTwentyOne, englishTwentyTwo, englishTwentyThree, englishTwentyFour, englishTwentyFive,
    englishTwentySix, englishTwentySeven, englishTwentyEight, englishTwentyNine, englishThirty
};
     for(String engSeries : englishSeries)
		System.out.println(engSeries);


String teluguSeries[] = {
    teluguOne, teluguTwo, teluguThree, teluguFour, teluguFive,
    teluguSix, teluguSeven, teluguEight, teluguNine, teluguTen,
    teluguEleven, teluguTwelve, teluguThirteen, teluguFourteen, teluguFifteen,
    teluguSixteen, teluguSeventeen, teluguEighteen, teluguNineteen, teluguTwenty,
    teluguTwentyOne, teluguTwentyTwo, teluguTwentyThree, teluguTwentyFour, teluguTwentyFive,
    teluguTwentySix, teluguTwentySeven, teluguTwentyEight, teluguTwentyNine, teluguThirty
};

    for(String telSeries : teluguSeries)
		System.out.println(telSeries);


String tamilSeries[] = {
    tamilOne, tamilTwo, tamilThree, tamilFour, tamilFive,
    tamilSix, tamilSeven, tamilEight, tamilNine, tamilTen,
    tamilEleven, tamilTwelve, tamilThirteen, tamilFourteen, tamilFifteen,
    tamilSixteen, tamilSeventeen, tamilEighteen, tamilNineteen, tamilTwenty,
    tamilTwentyOne, tamilTwentyTwo, tamilTwentyThree, tamilTwentyFour, tamilTwentyFive,
    tamilTwentySix, tamilTwentySeven, tamilTwentyEight, tamilTwentyNine, tamilThirty
};
    for(String tamSeries : tamilSeries)
		System.out.println(tamSeries);


String malayalamSeries[] = {
    malayalamOne, malayalamTwo, malayalamThree, malayalamFour, malayalamFive,
    malayalamSix, malayalamSeven, malayalamEight, malayalamNine, malayalamTen,
    malayalamEleven, malayalamTwelve, malayalamThirteen, malayalamFourteen, malayalamFifteen,
    malayalamSixteen, malayalamSeventeen, malayalamEighteen, malayalamNineteen, malayalamTwenty,
    malayalamTwentyOne, malayalamTwentyTwo, malayalamTwentyThree, malayalamTwentyFour, malayalamTwentyFive,
    malayalamTwentySix, malayalamTwentySeven, malayalamTwentyEight, malayalamTwentyNine, malayalamThirty
};
     for(String malSeries : malayalamSeries)
		System.out.println(malSeries);
	

String hindiSeries[] = {
    hindiOne, hindiTwo, hindiThree, hindiFour, hindiFive,
    hindiSix, hindiSeven, hindiEight, hindiNine, hindiTen,
    hindiEleven, hindiTwelve, hindiThirteen, hindiFourteen, hindiFifteen,
    hindiSixteen, hindiSeventeen, hindiEighteen, hindiNineteen, hindiTwenty,
    hindiTwentyOne, hindiTwentyTwo, hindiTwentyThree, hindiTwentyFour, hindiTwentyFive,
    hindiTwentySix, hindiTwentySeven, hindiTwentyEight, hindiTwentyNine, hindiThirty
};
   for(String hinSeries: hindiSeries)
	   System.out.println(hinSeries);*/

    getkannadaSeries();

     getEnglishSeries();
	 
	 getTamilSeries();
	 
    getTeluguSeries();
	
	 getMalayalamSeries();
	 
	 getHindiSeries();
		
		



    }
	
	static void getkannadaSeries(){
		for(String kanSeries : kannadaSeries){
			System.out.println(kanSeries);
		}
	}
	
	static void getEnglishSeries(){
		for(String engSeries : englishSeries) {
			System.out.println(engSeries);
		}
	}
	
	static void getTamilSeries() {
		for(String tamSeries : tamilSeries)  {
			System.out.println(tamSeries);
		}
	}
	
	static void getTeluguSeries(){
		for(String teluSeries: teluguSeries){
			System.out.println(teluSeries);
		}
	}
	
	static void getMalayalamSeries(){
		for(String malSeries : malayalamSeries) {
			System.out.println(malSeries);
		}
	}
	
	static void getHindiSeries()      {
		for(String hinSeries : hindiSeries) {
			System.out.println(hinSeries);
		}
	}
			
			
}
