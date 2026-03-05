class Jiohotstar {
	static String moviesLanguage[] = {"Kannada", "English", "Telugu", "Tamil", "Malayalam", "Hindi"};

       
       static String kannadaMovies[] = {
            "Kirik Party","KGF Chapter 1","KGF Chapter 2","Charlie 777","Kantara",
            "Rajakumara","Yuvarathnaa","Avane Srimannarayana","Bell Bottom","Ugramm",
            "Googly","RangiTaranga","Simple Agi Ondh Love Story","Paramathma","Mungaru Male",
            "Milana","Love Mocktail","Dia","Tagaru","Roberrt",
            "James","Hebbuli","Kotigobba","Ayogya","Chamak",
            "Navagraha","Mr and Mrs Ramachari","Lucia","Gaalipata","1st Rank Raju"
        };

        
        static String englishMovies[] = {
            "Inception","Interstellar","The Dark Knight","Avengers Endgame","Avengers Infinity War",
            "Titanic","Jurassic Park","Jurassic World","The Conjuring","The Nun",
            "IT","Spider Man No Way Home","Iron Man","Captain America Civil War","Doctor Strange",
            "The Batman","Superman","Wonder Woman","The Matrix","John Wick",
            "Fast and Furious","Mission Impossible Fallout","Transformers","King Kong","Kong Skull Island",
            "Godzilla","The Lion King","Frozen","Coco","Jumanji"
        };

        
        static String teluguMovies[] = {
            "RRR","Baahubali The Beginning","Baahubali 2","Pushpa The Rise","Pushpa The Rule",
            "Ala Vaikunthapurramuloo","Arjun Reddy","Magadheera","Eega","Pokiri",
            "Athadu","Gabbar Singh","Srimanthudu","Janatha Garage","Bharat Ane Nenu",
            "Kalki 2898 AD","Hi Nanna","Jersey","Fidaa","Race Gurram",
            "Temper","Sye","Chatrapathi","Simhadri","Indra",
            "Arya","Bommarillu","Manam","Geetha Govindam","Orange"
        };

        
        static String tamilMovies[] = {
            "Vikram","Leo","Master","Kaithi","Jailer",
            "Beast","Bigil","Theri","Mersal","Sivaji",
            "Enthiran","2.0","Soorarai Pottru","96","Asuran",
            "Viswasam","Petta","Darbar","Doctor","Don",
            "Love Today","Remo","Ghilli","Anniyan","Kaakha Kaakha",
            "Thuppakki","Kaththi","Varisu","Valimai","Ponniyin Selvan"
        };

       
        static String malayalamMovies[] = {
            "Drishyam","Drishyam 2","Premam","Bangalore Days","Minnal Murali",
            "2018","The Goat Life","Lucifer","Pulimurugan","Aavesham",
            "Manjummel Boys","Hridayam","Ustad Hotel","Charlie","Kumbalangi Nights",
            "Jallikattu","Take Off","Kurup","Virus","Bro Daddy",
            "Neram","Trance","Uyare","Android Kunjappan","Malik",
            "Jana Gana Mana","CID Moosa","Oppam","Thallumaala","Rorschach"
        };

       
        static String hindiMovies[] = {
            "3 Idiots","Dangal","PK","Lagaan","Sholay",
            "Dilwale Dulhania Le Jayenge","Kabir Singh","Pathaan","Jawan","Animal",
            "Gadar 2","Border","War","Tiger Zinda Hai","Bajrangi Bhaijaan",
            "Sultan","Andhadhun","Drishyam","Tumbbad","Bhool Bhulaiyaa",
            "Chennai Express","Kick","Don","Krrish","Raees",
            "Zindagi Na Milegi Dobara","Yeh Jawaani Hai Deewani","Brahmastra","Sanju","Article 15"
        };

    public static void main(String[] args) {
		
		getLanguages();
	   
	   getKannadaMovie();
	   
	   getHindiMovies();
	   
	   getEnglishMovies();
	   
	   getTamilMovies();
	   
	   getTeluguMovies();
	   
	   getMalyalamMovies();

        /*String ottName = "Jiohotstar";

       String moviesLanguage[] = {"Kannada", "English", "Telugu", "Tamil", "Malayalam", "Hindi"};

       
        String kannadaMovies[] = {
            "Kirik Party","KGF Chapter 1","KGF Chapter 2","Charlie 777","Kantara",
            "Rajakumara","Yuvarathnaa","Avane Srimannarayana","Bell Bottom","Ugramm",
            "Googly","RangiTaranga","Simple Agi Ondh Love Story","Paramathma","Mungaru Male",
            "Milana","Love Mocktail","Dia","Tagaru","Roberrt",
            "James","Hebbuli","Kotigobba","Ayogya","Chamak",
            "Navagraha","Mr and Mrs Ramachari","Lucia","Gaalipata","1st Rank Raju"
        };

        
        String englishMovies[] = {
            "Inception","Interstellar","The Dark Knight","Avengers Endgame","Avengers Infinity War",
            "Titanic","Jurassic Park","Jurassic World","The Conjuring","The Nun",
            "IT","Spider Man No Way Home","Iron Man","Captain America Civil War","Doctor Strange",
            "The Batman","Superman","Wonder Woman","The Matrix","John Wick",
            "Fast and Furious","Mission Impossible Fallout","Transformers","King Kong","Kong Skull Island",
            "Godzilla","The Lion King","Frozen","Coco","Jumanji"
        };

        
        String teluguMovies[] = {
            "RRR","Baahubali The Beginning","Baahubali 2","Pushpa The Rise","Pushpa The Rule",
            "Ala Vaikunthapurramuloo","Arjun Reddy","Magadheera","Eega","Pokiri",
            "Athadu","Gabbar Singh","Srimanthudu","Janatha Garage","Bharat Ane Nenu",
            "Kalki 2898 AD","Hi Nanna","Jersey","Fidaa","Race Gurram",
            "Temper","Sye","Chatrapathi","Simhadri","Indra",
            "Arya","Bommarillu","Manam","Geetha Govindam","Orange"
        };

        
        String tamilMovies[] = {
            "Vikram","Leo","Master","Kaithi","Jailer",
            "Beast","Bigil","Theri","Mersal","Sivaji",
            "Enthiran","2.0","Soorarai Pottru","96","Asuran",
            "Viswasam","Petta","Darbar","Doctor","Don",
            "Love Today","Remo","Ghilli","Anniyan","Kaakha Kaakha",
            "Thuppakki","Kaththi","Varisu","Valimai","Ponniyin Selvan"
        };

       
        String malayalamMovies[] = {
            "Drishyam","Drishyam 2","Premam","Bangalore Days","Minnal Murali",
            "2018","The Goat Life","Lucifer","Pulimurugan","Aavesham",
            "Manjummel Boys","Hridayam","Ustad Hotel","Charlie","Kumbalangi Nights",
            "Jallikattu","Take Off","Kurup","Virus","Bro Daddy",
            "Neram","Trance","Uyare","Android Kunjappan","Malik",
            "Jana Gana Mana","CID Moosa","Oppam","Thallumaala","Rorschach"
        };

       
        String hindiMovies[] = {
            "3 Idiots","Dangal","PK","Lagaan","Sholay",
            "Dilwale Dulhania Le Jayenge","Kabir Singh","Pathaan","Jawan","Animal",
            "Gadar 2","Border","War","Tiger Zinda Hai","Bajrangi Bhaijaan",
            "Sultan","Andhadhun","Drishyam","Tumbbad","Bhool Bhulaiyaa",
            "Chennai Express","Kick","Don","Krrish","Raees",
            "Zindagi Na Milegi Dobara","Yeh Jawaani Hai Deewani","Brahmastra","Sanju","Article 15"
        };

        System.out.println("Welcome to " + ottName);

       
        System.out.println(moviesLanguage[0]);
        System.out.println(moviesLanguage[1]);
        System.out.println(moviesLanguage[2]);
        System.out.println(moviesLanguage[3]);
        System.out.println(moviesLanguage[4]);
        System.out.println(moviesLanguage[5]);

      
        System.out.println(kannadaMovies[0]);
        System.out.println(kannadaMovies[1]);
        System.out.println(kannadaMovies[2]);
        System.out.println(kannadaMovies[3]);
        System.out.println(kannadaMovies[4]);
        System.out.println(kannadaMovies[5]);
        System.out.println(kannadaMovies[6]);
        System.out.println(kannadaMovies[7]);
        System.out.println(kannadaMovies[8]);
        System.out.println(kannadaMovies[9]);
        System.out.println(kannadaMovies[10]);
        System.out.println(kannadaMovies[11]);
        System.out.println(kannadaMovies[12]);
        System.out.println(kannadaMovies[13]);
        System.out.println(kannadaMovies[14]);
        System.out.println(kannadaMovies[15]);
        System.out.println(kannadaMovies[16]);
        System.out.println(kannadaMovies[17]);
        System.out.println(kannadaMovies[18]);
        System.out.println(kannadaMovies[19]);
        System.out.println(kannadaMovies[20]);
        System.out.println(kannadaMovies[21]);
        System.out.println(kannadaMovies[22]);
        System.out.println(kannadaMovies[23]);
        System.out.println(kannadaMovies[24]);
        System.out.println(kannadaMovies[25]);
        System.out.println(kannadaMovies[26]);
        System.out.println(kannadaMovies[27]);
        System.out.println(kannadaMovies[28]);
        System.out.println(kannadaMovies[29
		
		
		System.out.println(englishMovies[0]);
        System.out.println(englishMovies[1]);
        System.out.println(englishMovies[2]);
        System.out.println(englishMovies[3]);
        System.out.println(englishMovies[4]);
        System.out.println(englishMovies[5]);
        System.out.println(englishMovies[6]);
        System.out.println(englishMovies[7]);
        System.out.println(englishMovies[8]);
        System.out.println(englishMovies[9]);
        System.out.println(englishMovies[10]);
        System.out.println(englishMovies[11]);
        System.out.println(englishMovies[12]);
        System.out.println(englishMovies[13]);
        System.out.println(englishMovies[14]);
        System.out.println(englishMovies[15]);
        System.out.println(englishaMovies[16]);
        System.out.println(englishMovies[17]);
        System.out.println(englishMovies[18]);
        System.out.println(englishMovies[19]);
        System.out.println(englishMovies[20]);
        System.out.println(englishMovies[21]);
        System.out.println(englishMovies[22]);
        System.out.println(englishMovies[23]);
        System.out.println(englishMovies[24]);
        System.out.println(englishMovies[25]);
        System.out.println(englishMovies[26]);
        System.out.println(englishMovies[27]);
        System.out.println(englishMovies[28]);
        System.out.println(englishMovies[29]);
		
		
		System.out.println(teluguMovies[0]);
        System.out.println(telugumovies[1]);
        System.out.println(teluguMovies[2]);
        System.out.println(teluguMovies[3]);
        System.out.println(teluguMovies[4]);
        System.out.println(teluguMovies[5]);
        System.out.println(teluguMovies[6]);
        System.out.println(teluguMovies[7]);
        System.out.println(teluguMovies[8]);
        System.out.println(teluguMovies[9]);
        System.out.println(teluguMovies[10]);
        System.out.println(teluguMovies[11]);
        System.out.println(teluguMovies[12]);
        System.out.println(teluguMovies[13]);
        System.out.println(teluguMovies[14]);
        System.out.println(teluguMovies[15]);
        System.out.println(teluguaMovies[16]);
        System.out.println(teluguMovies[17]);
        System.out.println(teluguMovies[18]);
        System.out.println(teluguMovies[19]);
        System.out.println(teluguMovies[20]);
        System.out.println(teluguMovies[21]);
        System.out.println(teluguMovies[22]);
        System.out.println(teluguMovies[23]);
        System.out.println(teluguMovies[24]);
        System.out.println(teluguMovies[25]);
        System.out.println(teluguMovies[26]);
        System.out.println(teluguMovies[27]);
        System.out.println(teluguMovies[28]);
        System.out.println(teluguMovies[29]);
		
		System.out.println(tamilMovies[0]);
        System.out.println(tamilMovies[2]);
        System.out.println(tamilmovies[1]);
        System.out.println(tamilMovies[3]);
        System.out.println(tamilMovies[4]);
        System.out.println(tamilMovies[5]);
        System.out.println(tamilMovies[6]);
        System.out.println(tamilMovies[7]);
        System.out.println(tamilMovies[8]);
        System.out.println(tamilMovies[9]);
        System.out.println(tamilMovies[10]);
        System.out.println(tamilMovies[11]);
        System.out.println(tamilMovies[12]);
        System.out.println(tamilMovies[13]);
        System.out.println(tamilMovies[14]);
        System.out.println(tamilMovies[15]);
        System.out.println(tamilaMovies[16]);
        System.out.println(tamilMovies[17]);
        System.out.println(tamilMovies[18]);
        System.out.println(tamilMovies[19]);
        System.out.println(tamilMovies[20]);
        System.out.println(tamilMovies[21]);
        System.out.println(tamilMovies[22]);
        System.out.println(tamilMovies[23]);
        System.out.println(tamilMovies[24]);
        System.out.println(tamilMovies[25]);
        System.out.println(tamilMovies[26]);
        System.out.println(tamilMovies[27]);
        System.out.println(tamilMovies[28]);
        System.out.println(tamilMovies[29]);
		
		System.out.println(malayalamMovies[0]);
        System.out.println(malayalamMovies[2]);
        System.out.println(malayalammovies[1]);
        System.out.println(malayalamMovies[3]);
        System.out.println(malayalamMovies[4]);
        System.out.println(malayalamMovies[5]);
        System.out.println(malayalamMovies[6]);
        System.out.println(malayalamMovies[7]);
        System.out.println(malayalamMovies[8]);
        System.out.println(malayalamMovies[9]);
        System.out.println(malayalamMovies[10]);
        System.out.println(malayalamMovies[11]);
        System.out.println(malayalamMovies[12]);
        System.out.println(malayalamMovies[13]);
        System.out.println(malayalamMovies[14]);
        System.out.println(malayalamMovies[15]);
        System.out.println(malayalamMovies[16]);
        System.out.println(malayalamMovies[17]);
        System.out.println(malayalamMovies[18]);
        System.out.println(malayalamMovies[19]);
        System.out.println(malayalamMovies[20]);
        System.out.println(malayalamMovies[21]);
        System.out.println(malayalamMovies[22]);
        System.out.println(malayalamMovies[23]);
        System.out.println(malayalamMovies[24]);
        System.out.println(malayalamMovies[25]);
        System.out.println(malayalamMovies[26]);
        System.out.println(malayalamMovies[27]);
        System.out.println(malayalamMovies[28]);
        System.out.println(malayalamMovies[29]);
		
		
		System.out.println(HindiMovies[0]);
        System.out.println(HindiMovies[1]);
        System.out.println(HindiMovies[2]);
        System.out.println(HindiMovies[3]);
        System.out.println(HindiMovies[4]);
        System.out.println(HindiMovies[5]);
        System.out.println(HindiMovies[6]);
        System.out.println(HindiMovies[7]);
        System.out.println(HindiMovies[8]);
        System.out.println(HindiMovies[9]);
        System.out.println(HindiMovies[10]);
        System.out.println(HindiMovies[11]);
        System.out.println(HindiMovies[12]);
        System.out.println(HindiMovies[13]);
        System.out.println(HindiMovies[14]);
        System.out.println(HindiMovies[15]);
        System.out.println(HindiMovies[16]);
        System.out.println(HindiMovies[17]);
        System.out.println(HindiMovies[18]);
        System.out.println(HindiMovies[19]);
        System.out.println(HindiMovies[20]);
        System.out.println(HindiMovies[21]);
        System.out.println(HindiMovies[22]);
        System.out.println(HindiMovies[23]);
        System.out.println(HindiMovies[24]);
        System.out.println(HindiMovies[25]);
        System.out.println(HindiMovies[26]);
        System.out.println(HindiMovies[27]);
        System.out.println(HindiMovies[28]);
        System.out.println(HindiMovies[29 
    
        String kannadaOne = kannadaMovies[0]; System.out.println(kannadaOne);
        String kannadaTwo = kannadaMovies[1]; System.out.println(kannadaTwo);
        String kannadaThree = kannadaMovies[2]; System.out.println(kannadaThree);
        String kannadaFour = kannadaMovies[3]; System.out.println(kannadaFour);
        String kannadaFive = kannadaMovies[4]; System.out.println(kannadaFive);
        String kannadaSix = kannadaMovies[5]; System.out.println(kannadaSix);
        String kannadaSeven = kannadaMovies[6]; System.out.println(kannadaSeven);
        String kannadaEight = kannadaMovies[7]; System.out.println(kannadaEight);
        String kannadaNine = kannadaMovies[8]; System.out.println(kannadaNine);
        String kannadaTen = kannadaMovies[9]; System.out.println(kannadaTen);
        String kannadaEleven = kannadaMovies[10]; System.out.println(kannadaEleven);
        String kannadaTwelve = kannadaMovies[11]; System.out.println(kannadaTwelve);
        String kannadaThirteen = kannadaMovies[12]; System.out.println(kannadaThirteen);
        String kannadaFourteen = kannadaMovies[13]; System.out.println(kannadaFourteen);
        String kannadaFifteen = kannadaMovies[14]; System.out.println(kannadaFifteen);
        String kannadaSixteen = kannadaMovies[15]; System.out.println(kannadaSixteen);
        String kannadaSeventeen = kannadaMovies[16]; System.out.println(kannadaSeventeen);
        String kannadaEighteen = kannadaMovies[17]; System.out.println(kannadaEighteen);
        String kannadaNineteen = kannadaMovies[18]; System.out.println(kannadaNineteen);
        String kannadaTwenty = kannadaMovies[19]; System.out.println(kannadaTwenty);
        String kannadaTwentyOne = kannadaMovies[20]; System.out.println(kannadaTwentyOne);
        String kannadaTwentyTwo = kannadaMovies[21]; System.out.println(kannadaTwentyTwo);
        String kannadaTwentyThree = kannadaMovies[22]; System.out.println(kannadaTwentyThree);
        String kannadaTwentyFour = kannadaMovies[23]; System.out.println(kannadaTwentyFour);
        String kannadaTwentyFive = kannadaMovies[24]; System.out.println(kannadaTwentyFive);
        String kannadaTwentySix = kannadaMovies[25]; System.out.println(kannadaTwentySix);
        String kannadaTwentySeven = kannadaMovies[26]; System.out.println(kannadaTwentySeven);
        String kannadaTwentyEight = kannadaMovies[27]; System.out.println(kannadaTwentyEight);
        String kannadaTwentyNine = kannadaMovies[28]; System.out.println(kannadaTwentyNine);
        String kannadaThirty = kannadaMovies[29]; System.out.println(kannadaThirty);

                System.out.println("----- English Movies -----");
        String englishOne = englishMovies[0]; System.out.println(englishOne);
        String englishTwo = englishMovies[1]; System.out.println(englishTwo);
        String englishThree = englishMovies[2]; System.out.println(englishThree);
        String englishFour = englishMovies[3]; System.out.println(englishFour);
        String englishFive = englishMovies[4]; System.out.println(englishFive);
        String englishSix = englishMovies[5]; System.out.println(englishSix);
        String englishSeven = englishMovies[6]; System.out.println(englishSeven);
        String englishEight = englishMovies[7]; System.out.println(englishEight);
        String englishNine = englishMovies[8]; System.out.println(englishNine);
        String englishTen = englishMovies[9]; System.out.println(englishTen);
        String englishEleven = englishMovies[10]; System.out.println(englishEleven);
        String englishTwelve = englishMovies[11]; System.out.println(englishTwelve);
        String englishThirteen = englishMovies[12]; System.out.println(englishThirteen);
        String englishFourteen = englishMovies[13]; System.out.println(englishFourteen);
        String englishFifteen = englishMovies[14]; System.out.println(englishFifteen);
        String englishSixteen = englishMovies[15]; System.out.println(englishSixteen);
        String englishSeventeen = englishMovies[16]; System.out.println(englishSeventeen);
        String englishEighteen = englishMovies[17]; System.out.println(englishEighteen);
        String englishNineteen = englishMovies[18]; System.out.println(englishNineteen);
        String englishTwenty = englishMovies[19]; System.out.println(englishTwenty);
        String englishTwentyOne = englishMovies[20]; System.out.println(englishTwentyOne);
        String englishTwentyTwo = englishMovies[21]; System.out.println(englishTwentyTwo);
        String englishTwentyThree = englishMovies[22]; System.out.println(englishTwentyThree);
        String englishTwentyFour = englishMovies[23]; System.out.println(englishTwentyFour);
        String englishTwentyFive = englishMovies[24]; System.out.println(englishTwentyFive);
        String englishTwentySix = englishMovies[25]; System.out.println(englishTwentySix);
        String englishTwentySeven = englishMovies[26]; System.out.println(englishTwentySeven);
        String englishTwentyEight = englishMovies[27]; System.out.println(englishTwentyEight);
        String englishTwentyNine = englishMovies[28]; System.out.println(englishTwentyNine);
        String englishThirty = englishMovies[29]; System.out.println(englishThirty);

        System.out.println("----- Hindi Movies -----");
        String hindiOne = hindiMovies[0]; System.out.println(hindiOne);
        String hindiTwo = hindiMovies[1]; System.out.println(hindiTwo);
        String hindiThree = hindiMovies[2]; System.out.println(hindiThree);
        String hindiFour = hindiMovies[3]; System.out.println(hindiFour);
        String hindiFive = hindiMovies[4]; System.out.println(hindiFive);
        String hindiSix = hindiMovies[5]; System.out.println(hindiSix);
        String hindiSeven = hindiMovies[6]; System.out.println(hindiSeven);
        String hindiEight = hindiMovies[7]; System.out.println(hindiEight);
        String hindiNine = hindiMovies[8]; System.out.println(hindiNine);
        String hindiTen = hindiMovies[9]; System.out.println(hindiTen);
        String hindiEleven = hindiMovies[10]; System.out.println(hindiEleven);
        String hindiTwelve = hindiMovies[11]; System.out.println(hindiTwelve);
        String hindiThirteen = hindiMovies[12]; System.out.println(hindiThirteen);
        String hindiFourteen = hindiMovies[13]; System.out.println(hindiFourteen);
        String hindiFifteen = hindiMovies[14]; System.out.println(hindiFifteen);
        String hindiSixteen = hindiMovies[15]; System.out.println(hindiSixteen);
        String hindiSeventeen = hindiMovies[16]; System.out.println(hindiSeventeen);
        String hindiEighteen = hindiMovies[17]; System.out.println(hindiEighteen);
        String hindiNineteen = hindiMovies[18]; System.out.println(hindiNineteen);
        String hindiTwenty = hindiMovies[19]; System.out.println(hindiTwenty);
        String hindiTwentyOne = hindiMovies[20]; System.out.println(hindiTwentyOne);
        String hindiTwentyTwo = hindiMovies[21]; System.out.println(hindiTwentyTwo);
        String hindiTwentyThree = hindiMovies[22]; System.out.println(hindiTwentyThree);
        String hindiTwentyFour = hindiMovies[23]; System.out.println(hindiTwentyFour);
        String hindiTwentyFive = hindiMovies[24]; System.out.println(hindiTwentyFive);
        String hindiTwentySix = hindiMovies[25]; System.out.println(hindiTwentySix);
        String hindiTwentySeven = hindiMovies[26]; System.out.println(hindiTwentySeven);
        String hindiTwentyEight = hindiMovies[27]; System.out.println(hindiTwentyEight);
        String hindiTwentyNine = hindiMovies[28]; System.out.println(hindiTwentyNine);
        String hindiThirty = hindiMovies[29]; System.out.println(hindiThirty);

        System.out.println("----- Tamil Movies -----");
        String tamilOne = tamilMovies[0]; System.out.println(tamilOne);
        String tamilTwo = tamilMovies[1]; System.out.println(tamilTwo);
        String tamilThree = tamilMovies[2]; System.out.println(tamilThree);
        String tamilFour = tamilMovies[3]; System.out.println(tamilFour);
        String tamilFive = tamilMovies[4]; System.out.println(tamilFive);
        String tamilSix = tamilMovies[5]; System.out.println(tamilSix);
        String tamilSeven = tamilMovies[6]; System.out.println(tamilSeven);
        String tamilEight = tamilMovies[7]; System.out.println(tamilEight);
        String tamilNine = tamilMovies[8]; System.out.println(tamilNine);
        String tamilTen = tamilMovies[9]; System.out.println(tamilTen);
        String tamilEleven = tamilMovies[10]; System.out.println(tamilEleven);
        String tamilTwelve = tamilMovies[11]; System.out.println(tamilTwelve);
        String tamilThirteen = tamilMovies[12]; System.out.println(tamilThirteen);
        String tamilFourteen = tamilMovies[13]; System.out.println(tamilFourteen);
        String tamilFifteen = tamilMovies[14]; System.out.println(tamilFifteen);
        String tamilSixteen = tamilMovies[15]; System.out.println(tamilSixteen);
        String tamilSeventeen = tamilMovies[16]; System.out.println(tamilSeventeen);
        String tamilEighteen = tamilMovies[17]; System.out.println(tamilEighteen);
        String tamilNineteen = tamilMovies[18]; System.out.println(tamilNineteen);
        String tamilTwenty = tamilMovies[19]; System.out.println(tamilTwenty);
        String tamilTwentyOne = tamilMovies[20]; System.out.println(tamilTwentyOne);
        String tamilTwentyTwo = tamilMovies[21]; System.out.println(tamilTwentyTwo);
        String tamilTwentyThree = tamilMovies[22]; System.out.println(tamilTwentyThree);
        String tamilTwentyFour = tamilMovies[23]; System.out.println(tamilTwentyFour);
        String tamilTwentyFive = tamilMovies[24]; System.out.println(tamilTwentyFive);
        String tamilTwentySix = tamilMovies[25]; System.out.println(tamilTwentySix);
        String tamilTwentySeven = tamilMovies[26]; System.out.println(tamilTwentySeven);
        String tamilTwentyEight = tamilMovies[27]; System.out.println(tamilTwentyEight);
        String tamilTwentyNine = tamilMovies[28]; System.out.println(tamilTwentyNine);
        String tamilThirty = tamilMovies[29]; System.out.println(tamilThirty);

        System.out.println("----- Telugu Movies -----");
        String teluguOne = teluguMovies[0]; System.out.println(teluguOne);
        String teluguTwo = teluguMovies[1]; System.out.println(teluguTwo);
        String teluguThree = teluguMovies[2]; System.out.println(teluguThree);
        String teluguFour = teluguMovies[3]; System.out.println(teluguFour);
        String teluguFive = teluguMovies[4]; System.out.println(teluguFive);
        String teluguSix = teluguMovies[5]; System.out.println(teluguSix);
        String teluguSeven = teluguMovies[6]; System.out.println(teluguSeven);
        String teluguEight = teluguMovies[7]; System.out.println(teluguEight);
        String teluguNine = teluguMovies[8]; System.out.println(teluguNine);
        String teluguTen = teluguMovies[9]; System.out.println(teluguTen);
        String teluguEleven = teluguMovies[10]; System.out.println(teluguEleven);
        String teluguTwelve = teluguMovies[11]; System.out.println(teluguTwelve);
        String teluguThirteen = teluguMovies[12]; System.out.println(teluguThirteen);
        String teluguFourteen = teluguMovies[13]; System.out.println(teluguFourteen);
        String teluguFifteen = teluguMovies[14]; System.out.println(teluguFifteen);
        String teluguSixteen = teluguMovies[15]; System.out.println(teluguSixteen);
        String teluguSeventeen = teluguMovies[16]; System.out.println(teluguSeventeen);
        String teluguEighteen = teluguMovies[17]; System.out.println(teluguEighteen);
        String teluguNineteen = teluguMovies[18]; System.out.println(teluguNineteen);
        String teluguTwenty = teluguMovies[19]; System.out.println(teluguTwenty);
        String teluguTwentyOne = teluguMovies[20]; System.out.println(teluguTwentyOne);
        String teluguTwentyTwo = teluguMovies[21]; System.out.println(teluguTwentyTwo);
        String teluguTwentyThree = teluguMovies[22]; System.out.println(teluguTwentyThree);
        String teluguTwentyFour = teluguMovies[23]; System.out.println(teluguTwentyFour);
        String teluguTwentyFive = teluguMovies[24]; System.out.println(teluguTwentyFive);
        String teluguTwentySix = teluguMovies[25]; System.out.println(teluguTwentySix);
        String teluguTwentySeven = teluguMovies[26]; System.out.println(teluguTwentySeven);
        String teluguTwentyEight = teluguMovies[27]; System.out.println(teluguTwentyEight);
        String teluguTwentyNine = teluguMovies[28]; System.out.println(teluguTwentyNine);
        String teluguThirty = teluguMovies[29]; System.out.println(teluguThirty);

        System.out.println("----- Malayalam Movies -----");
        String malayalamOne = malayalamMovies[0]; System.out.println(malayalamOne);
        String malayalamTwo = malayalamMovies[1]; System.out.println(malayalamTwo);
        String malayalamThree = malayalamMovies[2]; System.out.println(malayalamThree);
        String malayalamFour = malayalamMovies[3]; System.out.println(malayalamFour);
        String malayalamFive = malayalamMovies[4]; System.out.println(malayalamFive);
        String malayalamSix = malayalamMovies[5]; System.out.println(malayalamSix);
        String malayalamSeven = malayalamMovies[6]; System.out.println(malayalamSeven);
        String malayalamEight = malayalamMovies[7]; System.out.println(malayalamEight);
        String malayalamNine = malayalamMovies[8]; System.out.println(malayalamNine);
        String malayalamTen = malayalamMovies[9]; System.out.println(malayalamTen);
        String malayalamEleven = malayalamMovies[10]; System.out.println(malayalamEleven);
        String malayalamTwelve = malayalamMovies[11]; System.out.println(malayalamTwelve);
        String malayalamThirteen = malayalamMovies[12]; System.out.println(malayalamThirteen);
        String malayalamFourteen = malayalamMovies[13]; System.out.println(malayalamFourteen);
        String malayalamFifteen = malayalamMovies[14]; System.out.println(malayalamFifteen);
        String malayalamSixteen = malayalamMovies[15]; System.out.println(malayalamSixteen);
        String malayalamSeventeen = malayalamMovies[16]; System.out.println(malayalamSeventeen);
        String malayalamEighteen = malayalamMovies[17]; System.out.println(malayalamEighteen);
        String malayalamNineteen = malayalamMovies[18]; System.out.println(malayalamNineteen);
        String malayalamTwenty = malayalamMovies[19]; System.out.println(malayalamTwenty);
        String malayalamTwentyOne = malayalamMovies[20]; System.out.println(malayalamTwentyOne);
        String malayalamTwentyTwo = malayalamMovies[21]; System.out.println(malayalamTwentyTwo);
        String malayalamTwentyThree = malayalamMovies[22]; System.out.println(malayalamTwentyThree);
        String malayalamTwentyFour = malayalamMovies[23]; System.out.println(malayalamTwentyFour);
        String malayalamTwentyFive = malayalamMovies[24]; System.out.println(malayalamTwentyFive);
        String malayalamTwentySix = malayalamMovies[25]; System.out.println(malayalamTwentySix);
        String malayalamTwentySeven = malayalamMovies[26]; System.out.println(malayalamTwentySeven);
        String malayalamTwentyEight = malayalamMovies[27]; System.out.println(malayalamTwentyEight);
        String malayalamTwentyNine = malayalamMovies[28]; System.out.println(malayalamTwentyNine);
        String malayalamThirty = malayalamMovies[29]; System.out.println(malayalamThirty); 
		
String kannadaOne = "Kirik Party";
String kannadaTwo = "KGF Chapter 1";
String kannadaThree = "KGF Chapter 2";
String kannadaFour = "Charlie 777";
String kannadaFive = "Kantara";
String kannadaSix = "Rajakumara";
String kannadaSeven = "Yuvarathnaa";
String kannadaEight = "Avane Srimannarayana";
String kannadaNine = "Bell Bottom";
String kannadaTen = "Ugramm";
String kannadaEleven = "Googly";
String kannadaTwelve = "RangiTaranga";
String kannadaThirteen = "Simple Agi Ondh Love Story";
String kannadaFourteen = "Paramathma";
String kannadaFifteen = "Mungaru Male";
String kannadaSixteen = "Milana";
String kannadaSeventeen = "Love Mocktail";
String kannadaEighteen = "Dia";
String kannadaNineteen = "Tagaru";
String kannadaTwenty = "Roberrt";
String kannadaTwentyOne = "James";
String kannadaTwentyTwo = "Hebbuli";
String kannadaTwentyThree = "Kotigobba";
String kannadaTwentyFour = "Ayogya";
String kannadaTwentyFive = "Chamak";
String kannadaTwentySix = "Navagraha";
String kannadaTwentySeven = "Mr and Mrs Ramachari";
String kannadaTwentyEight = "Lucia";
String kannadaTwentyNine = "Gaalipata";
String kannadaThirty = "1st Rank Raju";

String englishOne = "Inception";
String englishTwo = "Interstellar";
String englishThree = "The Dark Knight";
String englishFour = "Avengers Endgame";
String englishFive = "Avengers Infinity War";
String englishSix = "Titanic";
String englishSeven = "Jurassic Park";
String englishEight = "Jurassic World";
String englishNine = "The Conjuring";
String englishTen = "The Nun";
String englishEleven = "IT";
String englishTwelve = "Spider Man No Way Home";
String englishThirteen = "Iron Man";
String englishFourteen = "Captain America Civil War";
String englishFifteen = "Doctor Strange";
String englishSixteen = "The Batman";
String englishSeventeen = "Superman";
String englishEighteen = "Wonder Woman";
String englishNineteen = "The Matrix";
String englishTwenty = "John Wick";
String englishTwentyOne = "Fast and Furious";
String englishTwentyTwo = "Mission Impossible Fallout";
String englishTwentyThree = "Transformers";
String englishTwentyFour = "King Kong";
String englishTwentyFive = "Kong Skull Island";
String englishTwentySix = "Godzilla";
String englishTwentySeven = "The Lion King";
String englishTwentyEight = "Frozen";
String englishTwentyNine = "Coco";
String englishThirty = "Jumanji";

String teluguOne = "RRR";
String teluguTwo = "Baahubali The Beginning";
String teluguThree = "Baahubali 2";
String teluguFour = "Pushpa The Rise";
String teluguFive = "Pushpa The Rule";
String teluguSix = "Ala Vaikunthapurramuloo";
String teluguSeven = "Arjun Reddy";
String teluguEight = "Magadheera";
String teluguNine = "Eega";
String teluguTen = "Pokiri";
String teluguEleven = "Athadu";
String teluguTwelve = "Gabbar Singh";
String teluguThirteen = "Srimanthudu";
String teluguFourteen = "Janatha Garage";
String teluguFifteen = "Bharat Ane Nenu";
String teluguSixteen = "Kalki 2898 AD";
String teluguSeventeen = "Hi Nanna";
String teluguEighteen = "Jersey";
String teluguNineteen = "Fidaa";
String teluguTwenty = "Race Gurram";
String teluguTwentyOne = "Temper";
String teluguTwentyTwo = "Sye";
String teluguTwentyThree = "Chatrapathi";
String teluguTwentyFour = "Simhadri";
String teluguTwentyFive = "Indra";
String teluguTwentySix = "Arya";
String teluguTwentySeven = "Bommarillu";
String teluguTwentyEight = "Manam";
String teluguTwentyNine = "Geetha Govindam";
String teluguThirty = "Orange";

String tamilOne = "Vikram";
String tamilTwo = "Leo";
String tamilThree = "Master";
String tamilFour = "Kaithi";
String tamilFive = "Jailer";
String tamilSix = "Beast";
String tamilSeven = "Bigil";
String tamilEight = "Theri";
String tamilNine = "Mersal";
String tamilTen = "Sivaji";
String tamilEleven = "Enthiran";
String tamilTwelve = "2.0";
String tamilThirteen = "Soorarai Pottru";
String tamilFourteen = "96";
String tamilFifteen = "Asuran";
String tamilSixteen = "Viswasam";
String tamilSeventeen = "Petta";
String tamilEighteen = "Darbar";
String tamilNineteen = "Doctor";
String tamilTwenty = "Don";
String tamilTwentyOne = "Love Today";
String tamilTwentyTwo = "Remo";
String tamilTwentyThree = "Ghilli";
String tamilTwentyFour = "Anniyan";
String tamilTwentyFive = "Kaakha Kaakha";
String tamilTwentySix = "Thuppakki";
String tamilTwentySeven = "Kaththi";
String tamilTwentyEight = "Varisu";
String tamilTwentyNine = "Valimai";
String tamilThirty = "Ponniyin Selvan";

String malayalamOne = "Drishyam";
String malayalamTwo = "Drishyam 2";
String malayalamThree = "Premam";
String malayalamFour = "Bangalore Days";
String malayalamFive = "Minnal Murali";
String malayalamSix = "2018";
String malayalamSeven = "The Goat Life";
String malayalamEight = "Lucifer";
String malayalamNine = "Pulimurugan";
String malayalamTen = "Aavesham";
String malayalamEleven = "Manjummel Boys";
String malayalamTwelve = "Hridayam";
String malayalamThirteen = "Ustad Hotel";
String malayalamFourteen = "Charlie";
String malayalamFifteen = "Kumbalangi Nights";
String malayalamSixteen = "Jallikattu";
String malayalamSeventeen = "Take Off";
String malayalamEighteen = "Kurup";
String malayalamNineteen = "Virus";
String malayalamTwenty = "Bro Daddy";
String malayalamTwentyOne = "Neram";
String malayalamTwentyTwo = "Trance";
String malayalamTwentyThree = "Uyare";
String malayalamTwentyFour = "Android Kunjappan";
String malayalamTwentyFive = "Malik";
String malayalamTwentySix = "Jana Gana Mana";
String malayalamTwentySeven = "CID Moosa";
String malayalamTwentyEight = "Oppam";
String malayalamTwentyNine = "Thallumaala";
String malayalamThirty = "Rorschach";

String hindiOne = "3 Idiots";
String hindiTwo = "Dangal";
String hindiThree = "PK";
String hindiFour = "Lagaan";
String hindiFive = "Sholay";
String hindiSix = "Dilwale Dulhania Le Jayenge";
String hindiSeven = "Kabir Singh";
String hindiEight = "Pathaan";
String hindiNine = "Jawan";
String hindiTen = "Animal";
String hindiEleven = "Gadar 2";
String hindiTwelve = "Border";
String hindiThirteen = "War";
String hindiFourteen = "Tiger Zinda Hai";
String hindiFifteen = "Bajrangi Bhaijaan";
String hindiSixteen = "Sultan";
String hindiSeventeen = "Andhadhun";
String hindiEighteen = "Drishyam";
String hindiNineteen = "Tumbbad";
String hindiTwenty = "Bhool Bhulaiyaa";
String hindiTwentyOne = "Chennai Express";
String hindiTwentyTwo = "Kick";
String hindiTwentyThree = "Don";
String hindiTwentyFour = "Krrish";
String hindiTwentyFive = "Raees";
String hindiTwentySix = "Zindagi Na Milegi Dobara";
String hindiTwentySeven = "Yeh Jawaani Hai Deewani";
String hindiTwentyEight = "Brahmastra";
String hindiTwentyNine = "Sanju";
String hindiThirty = "Article 15";


String kannadaMovies[] = {
    kannadaOne, kannadaTwo, kannadaThree, kannadaFour, kannadaFive,
    kannadaSix, kannadaSeven, kannadaEight, kannadaNine, kannadaTen,
    kannadaEleven, kannadaTwelve, kannadaThirteen, kannadaFourteen, kannadaFifteen,
    kannadaSixteen, kannadaSeventeen, kannadaEighteen, kannadaNineteen, kannadaTwenty,
    kannadaTwentyOne, kannadaTwentyTwo, kannadaTwentyThree, kannadaTwentyFour, kannadaTwentyFive,
    kannadaTwentySix, kannadaTwentySeven, kannadaTwentyEight, kannadaTwentyNine, kannadaThirty
}; 
    for(String kannadaMovie : kannadaMovies)
		System.out.println( kannadaMovie);


String englishMovies[] = {
    englishOne, englishTwo, englishThree, englishFour, englishFive,
    englishSix, englishSeven, englishEight, englishNine, englishTen,
    englishEleven, englishTwelve, englishThirteen, englishFourteen, englishFifteen,
    englishSixteen, englishSeventeen, englishEighteen, englishNineteen, englishTwenty,
    englishTwentyOne, englishTwentyTwo, englishTwentyThree, englishTwentyFour, englishTwentyFive,
    englishTwentySix, englishTwentySeven, englishTwentyEight, englishTwentyNine, englishThirty
};

    for(String englishMovie : englishMovies)
		 System.out.println(englishMovie);


String teluguMovies[] = {
    teluguOne, teluguTwo, teluguThree, teluguFour, teluguFive,
    teluguSix, teluguSeven, teluguEight, teluguNine, teluguTen,
    teluguEleven, teluguTwelve, teluguThirteen, teluguFourteen, teluguFifteen,
    teluguSixteen, teluguSeventeen, teluguEighteen, teluguNineteen, teluguTwenty,
    teluguTwentyOne, teluguTwentyTwo, teluguTwentyThree, teluguTwentyFour, teluguTwentyFive,
    teluguTwentySix, teluguTwentySeven, teluguTwentyEight, teluguTwentyNine, teluguThirty
};
    for(String teluguMovie : teluguMovies)
		 System.out.println(teluguMovie);


String tamilMovies[] = {
    tamilOne, tamilTwo, tamilThree, tamilFour, tamilFive,
    tamilSix, tamilSeven, tamilEight, tamilNine, tamilTen,
    tamilEleven, tamilTwelve, tamilThirteen, tamilFourteen, tamilFifteen,
    tamilSixteen, tamilSeventeen, tamilEighteen, tamilNineteen, tamilTwenty,
    tamilTwentyOne, tamilTwentyTwo, tamilTwentyThree, tamilTwentyFour, tamilTwentyFive,
    tamilTwentySix, tamilTwentySeven, tamilTwentyEight, tamilTwentyNine, tamilThirty
};

  for(String tamilMovie : tamilMovies)
		 System.out.println(tamilMovie);


String malayalamMovies[] = {
    malayalamOne, malayalamTwo, malayalamThree, malayalamFour, malayalamFive,
    malayalamSix, malayalamSeven, malayalamEight, malayalamNine, malayalamTen,
    malayalamEleven, malayalamTwelve, malayalamThirteen, malayalamFourteen, malayalamFifteen,
    malayalamSixteen, malayalamSeventeen, malayalamEighteen, malayalamNineteen, malayalamTwenty,
    malayalamTwentyOne, malayalamTwentyTwo, malayalamTwentyThree, malayalamTwentyFour, malayalamTwentyFive,
    malayalamTwentySix, malayalamTwentySeven, malayalamTwentyEight, malayalamTwentyNine, malayalamThirty
};

for(String malayalamMovie : malayalamMovies)
		 System.out.println(malayalamMovie);


String hindiMovies[] = {
    hindiOne, hindiTwo, hindiThree, hindiFour, hindiFive,
    hindiSix, hindiSeven, hindiEight, hindiNine, hindiTen,
    hindiEleven, hindiTwelve, hindiThirteen, hindiFourteen, hindiFifteen,
    hindiSixteen, hindiSeventeen, hindiEighteen, hindiNineteen, hindiTwenty,
    hindiTwentyOne, hindiTwentyTwo, hindiTwentyThree, hindiTwentyFour, hindiTwentyFive,
    hindiTwentySix, hindiTwentySeven, hindiTwentyEight, hindiTwentyNine, hindiThirty
};

for(String hindiMovie : hindiMovies)
		System.out.println(hindiMovie);*/
	}
	
	 static void getLanguages() {
	   for(String language : moviesLanguage){
		   System.out.println(language);
	}
}
	static void getKannadaMovie() {
		for(String kannadaMovie : kannadaMovies){
			System.out.println(kannadaMovie);
		}
	}
		
		static void getEnglishMovies() {
			for(String englishMovie : englishMovies){
				System.out.println(englishMovie);
			}
		}
	
	    static void getTamilMovies() {
			for(String tamilMovie: tamilMovies){
				System.out.println(tamilMovie);
			}
		}
		
		static void  getTeluguMovies() {
			for(String teluguMovie : teluguMovies) {
				System.out.println(teluguMovie);
			}
		}
		
		static void getHindiMovies() {
			for(String hindiMovie : hindiMovies) {
				System.out.println(hindiMovie);
			}
		}
		
		static void getMalyalamMovies() {
			for(String malayalamMovie : malayalamMovies) {
				System.out.println(malayalamMovie);
			}
		}
				
}
