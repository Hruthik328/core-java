class Netflix {
	
	   static String ottName = "Netflix";
	   static String Movieslanguage[] = {"kannada", "English", "Hindi", "Tamil", "Telugu", "Malyalam"};
       static String kannadaMovies []={"KGF:Chapter 1","KGF:Chapter 2","Kantara","Salar","Vikrant Rona","Mufti","Tagaru","Ugram","UI","Dasara","Bhageera","Hi Nanna","Kurup",
                                  "Rathnan Prapancha","Thithi","U-Turn","Kahi","Urvi","Hombanna","Murphy","Aana","Beast","Katteri","Virupaksha","The Ghost","Dia","Charlie","Love Mocktail","Lucia","Ranna"};

       static String englishMovies []={"Enola holmes","The king","My oxford year","The Guilty","The Wonder","Don't Look Up","The IrishMan","Bird Box","6 Underground",
       "The Thursday Murder Club","The gray man","Heart of Stone","The Dig","Outlaw king","Havoc","He's the best","Rebecca","Enola Holmes2","Murder Mystery","carry on","Joy",
	   "The Electric state","Red Notice","The life list","The Unforgivable","Triple Frontier","Reptile","The Half of it","Extraction","Jay Kelly"};

       static String hindiMovies []={"tehran","jaat","dhadak 2","sector 36","khufiya","bheed","deva","do patti","major","jaane jaan","pagglait","guilty","article 15",
       "roohi","raid 2","kathal","ittefaq","shaitaan","badla","chhaava","sikandar","dhamaka","jigra","ludo","maska","war","bulbbul","mardaani 2","animal","anek"};

       static String tamilMovies []={"kaantha","aaryan","dude","dear","maareesan","visaranai","theera kaadhal","thug life","perusu","oho enthan baby","sinam",
       "sillu karuppatti","good bad ugly","retro","maharaj","vaathi","meiyazhagan","Enthiran","2.0","Vikram","Master","Jailer","Leo","Bigil","Kaithi","Asuran","Viswasam",
       "Petta","Mersal","Theri","nniyan","Ghajini","Sivaji","Kabali","Darbar","Ratsasan","Soorarai Pottru","96","Vada Chennai","Karnan","Ponniyin Selvan 1"};

       static String teluguMovies []={"premante","the girlfriend","telusu kada","little hearts","champion","8 vasantalu","court","kingdom","thammudu","thandel","Jersey",
       "Rangasthalam","Dear Comrade","Maharshi","Bharat Ane Nenu","KGF Chapter 1","KGF Chapter 2","Chatrapathi","Athadu","Pokiri",
       "Temper","Julayi","Gabbar Singh","Dookudu","Khaidi No 150","Oopiri","Geetha Govindam","Hello","Acharya","Vikramarkudu"};

       static String malayalamMovies[] = {"Drishyam","Premam","Lucifer","Pulimurugan","Bangalore Days","Kumbalangi Nights","Jana Gana Mana","Ayyappanum Koshiyum","Minnal Murali","2018",
       "Neru","Rorschach","Trance","Jallikattu","The Great Indian Kitchen","Anjaam Pathiraa","Nayattu","Charlie","Ustad Hotel","Take Off","Oppam","Ishq","Android Kunjappan",
             "Kurup","Bheeshma Parvam","CBI 5","Thallumaala","Malik","Kaathal","Home"};

   public static void main (String [] args){
	   
	   getLanguages();
	   
	   getKannadaMovie();
	   
	   getHindiMovies();
	   
	   getEnglishMovies();
	   
	   getTamilMovies();
	   
	   getTeluguMovies();
	   
	   getMalyalamMovies();

/*String ottName = "Netflix";
String Movieslanguage[] = {"kannada", "English", "Hindi", "Tamil", "Telugu", "Malyalam"};
String kannadaMovies []={"KGF:Chapter 1","KGF:Chapter 2","Kantara","Salar","Vikrant Rona","Mufti","Tagaru","Ugram","UI","Dasara","Bhageera","Hi Nanna","Kurup",
"Rathnan Prapancha","Thithi","U-Turn","Kahi","Urvi","Hombanna","Murphy","Aana","Beast","Katteri","Virupaksha","The Ghost","Dia","Charlie","Love Mocktail","Lucia","Ranna"};

String englishMovies []={"Enola holmes","The king","My oxford year","The Guilty","The Wonder","Don't Look Up","The IrishMan","Bird Box","6 Underground",
"The Thursday Murder Club","The gray man","Heart of Stone","The Dig","Outlaw king","Havoc","He's the best","Rebecca","Enola Holmes2","Murder Mystery","carry on","Joy",
"The Electric state","Red Notice","The life list","The Unforgivable","Triple Frontier","Reptile","The Half of it","Extraction","Jay Kelly"};

String hindiMovies []={"tehran","jaat","dhadak 2","sector 36","khufiya","bheed","deva","do patti","major","jaane jaan","pagglait","guilty","article 15",
"roohi","raid 2","kathal","ittefaq","shaitaan","badla","chhaava","sikandar","dhamaka","jigra","ludo","maska","war","bulbbul","mardaani 2","animal","anek"};

String tamilMovies []={"kaantha","aaryan","dude","dear","maareesan","visaranai","theera kaadhal","thug life","perusu","oho enthan baby","sinam",
"sillu karuppatti","good bad ugly","retro","maharaj","vaathi","meiyazhagan","Enthiran","2.0","Vikram","Master","Jailer","Leo","Bigil","Kaithi","Asuran","Viswasam",
"Petta","Mersal","Theri","nniyan","Ghajini","Sivaji","Kabali","Darbar","Ratsasan","Soorarai Pottru","96","Vada Chennai","Karnan","Ponniyin Selvan 1"};

String teluguMovies []={"premante","the girlfriend","telusu kada","little hearts","champion","8 vasantalu","court","kingdom","thammudu","thandel","Jersey",
"Rangasthalam","Dear Comrade","Maharshi","Bharat Ane Nenu","KGF Chapter 1","KGF Chapter 2","Chatrapathi","Athadu","Pokiri",
"Temper","Julayi","Gabbar Singh","Dookudu","Khaidi No 150","Oopiri","Geetha Govindam","Hello","Acharya","Vikramarkudu"};

String malayalamMovies[] = {"Drishyam","Premam","Lucifer","Pulimurugan","Bangalore Days","Kumbalangi Nights","Jana Gana Mana","Ayyappanum Koshiyum","Minnal Murali","2018",
"Neru","Rorschach","Trance","Jallikattu","The Great Indian Kitchen","Anjaam Pathiraa","Nayattu","Charlie","Ustad Hotel","Take Off","Oppam","Ishq","Android Kunjappan",
"Kurup","Bheeshma Parvam","CBI 5","Thallumaala","Malik","Kaathal","Home"};

System.out.println("The Ott Platform Name is :" +ottName);
System.out.println("List the Different Language Category of movies :");
System.out.println(kannadaMovies[0]+"\n"+
				   kannadaMovies[1]+"\n"+
				   kannadaMovies[2]+"\n"+
				   kannadaMovies[3]+"\n"+
				   kannadaMovies[4]+"\n"+
				   kannadaMovies[5]+"\n"+
				   kannadaMovies[6]+"\n"+
				   kannadaMovies[7]+"\n"+
				   kannadaMovies[8]+"\n"+
				   kannadaMovies[9]+"\n"+
				   kannadaMovies[10]+"\n"+
				   kannadaMovies[11]+"\n"+
				   kannadaMovies[12]+"\n"+
				   kannadaMovies[13]+"\n"+
				   kannadaMovies[14]+"\n"+
				   kannadaMovies[15]+"\n"+
				   kannadaMovies[16]+"\n"+
				   kannadaMovies[17]+"\n"+
				   kannadaMovies[18]+"\n"+
				   kannadaMovies[19]+"\n"+
				   kannadaMovies[20]+"\n"+
				   kannadaMovies[21]+"\n"+
				   kannadaMovies[22]+"\n"+
				   kannadaMovies[23]+"\n"+
				   kannadaMovies[24]+"\n"+
				   kannadaMovies[25]+"\n"+
				   kannadaMovies[26]+"\n"+
				   kannadaMovies[27]+"\n"+
				   kannadaMovies[28]+"\n"+
				   kannadaMovies[29]);
				   
System.out.println(englishMovies[0]+"\n"+
				   englishMovies[1]+"\n"+
				   englishMovies[2]+"\n"+
				   englishMovies[3]+"\n"+
				   englishMovies[4]+"\n"+
				   englishMovies[5]+"\n"+
				   englishMovies[6]+"\n"+
				   englishMovies[7]+"\n"+
				   englishMovies[8]+"\n"+
				   englishMovies[9]+"\n"+
				   englishMovies[10]+"\n"+
				   englishMovies[11]+"\n"+
				   englishMovies[12]+"\n"+
				   englishMovies[13]+"\n"+
				   englishMovies[14]+"\n"+
				   englishMovies[15]+"\n"+
				   englishMovies[16]+"\n"+
				   englishMovies[17]+"\n"+
				   englishMovies[18]+"\n"+
				   englishMovies[19]+"\n"+
				   englishMovies[20]+"\n"+
				   englishMovies[21]+"\n"+
				   englishMovies[22]+"\n"+
				   englishMovies[23]+"\n"+
				   englishMovies[24]+"\n"+
				   englishMovies[25]+"\n"+
				   englishMovies[26]+"\n"+
				   englishMovies[27]+"\n"+
				   englishMovies[28]+"\n"+
				   englishMovies[29]);
				   
System.out.println(hindiMovies[0]+"\n"+
				   hindiMovies[1]+"\n"+
				   hindiMovies[2]+"\n"+
				   hindiMovies[3]+"\n"+
				   hindiMovies[4]+"\n"+
				   hindiMovies[5]+"\n"+
				   hindiMovies[6]+"\n"+
				   hindiMovies[7]+"\n"+
				   hindiMovies[8]+"\n"+
				   hindiMovies[9]+"\n"+
				   hindiMovies[10]+"\n"+
				   hindiMovies[11]+"\n"+
				   hindiMovies[12]+"\n"+
				   hindiMovies[13]+"\n"+
				   hindiMovies[14]+"\n"+
				   hindiMovies[15]+"\n"+
				   hindiMovies[16]+"\n"+
				   hindiMovies[17]+"\n"+
				   hindiMovies[18]+"\n"+
				   hindiMovies[19]+"\n"+
				   hindiMovies[20]+"\n"+
				   hindiMovies[21]+"\n"+
				   hindiMovies[22]+"\n"+
				   hindiMovies[23]+"\n"+
				   hindiMovies[24]+"\n"+
				   hindiMovies[25]+"\n"+
				   hindiMovies[26]+"\n"+
				   hindiMovies[27]+"\n"+
				   hindiMovies[28]+"\n"+
				   hindiMovies[29]);
				   

System.out.println(tamilMovies[0]+"\n"+
                   tamilMovies[1]+"\n"+
                   tamilMovies[2]+"\n"+
                   tamilMovies[3]+"\n"+
                   tamilMovies[4]+"\n"+
                   tamilMovies[5]+"\n"+
                   tamilMovies[6]+"\n"+
                   tamilMovies[7]+"\n"+
                   tamilMovies[8]+"\n"+
                   tamilMovies[9]+"\n"+
                   tamilMovies[10]+"\n"+
                   tamilMovies[11]+"\n"+
                   tamilMovies[12]+"\n"+
                   tamilMovies[13]+"\n"+
                   tamilMovies[14]+"\n"+
                   tamilMovies[15]+"\n"+
                   tamilMovies[16]+"\n"+
                   tamilMovies[17]+"\n"+
                   tamilMovies[18]+"\n"+
                   tamilMovies[19]+"\n"+
                   tamilMovies[20]+"\n"+
                   tamilMovies[21]+"\n"+
                   tamilMovies[22]+"\n"+
                   tamilMovies[23]+"\n"+
                   tamilMovies[24]+"\n"+
                   tamilMovies[25]+"\n"+
                   tamilMovies[26]+"\n"+
                   tamilMovies[27]+"\n"+
                   tamilMovies[28]+"\n"+
                   tamilMovies[29]);

System.out.println(teluguMovies[0]+"\n"+
                   teluguMovies[1]+"\n"+
                   teluguMovies[2]+"\n"+
                   teluguMovies[3]+"\n"+
                   teluguMovies[4]+"\n"+
                   teluguMovies[5]+"\n"+
                   teluguMovies[6]+"\n"+
                   teluguMovies[7]+"\n"+
                   teluguMovies[8]+"\n"+
                   teluguMovies[9]+"\n"+
                   teluguMovies[10]+"\n"+
                   teluguMovies[11]+"\n"+
                   teluguMovies[12]+"\n"+
                   teluguMovies[13]+"\n"+
                   teluguMovies[14]+"\n"+
                   teluguMovies[15]+"\n"+
                   teluguMovies[16]+"\n"+
                   teluguMovies[17]+"\n"+
                   teluguMovies[18]+"\n"+
                   teluguMovies[19]+"\n"+
                   teluguMovies[20]+"\n"+
                   teluguMovies[21]+"\n"+
                   teluguMovies[22]+"\n"+
                   teluguMovies[23]+"\n"+
                   teluguMovies[24]+"\n"+
                   teluguMovies[25]+"\n"+
                   teluguMovies[26]+"\n"+
                   teluguMovies[27]+"\n"+
                   teluguMovies[28]+"\n"+
                   teluguMovies[29]);
				   				   

System.out.println(malayalamMovies[0]+"\n"+
                   malayalamMovies[1]+"\n"+
                   malayalamMovies[2]+"\n"+
                   malayalamMovies[3]+"\n"+
                   malayalamMovies[4]+"\n"+
                   malayalamMovies[5]+"\n"+
                   malayalamMovies[6]+"\n"+
                   malayalamMovies[7]+"\n"+
                   malayalamMovies[8]+"\n"+
                   malayalamMovies[9]+"\n"+
                   malayalamMovies[10]+"\n"+
                   malayalamMovies[11]+"\n"+
                   malayalamMovies[12]+"\n"+
                   malayalamMovies[13]+"\n"+
                   malayalamMovies[14]+"\n"+
                   malayalamMovies[15]+"\n"+
                   malayalamMovies[16]+"\n"+
                   malayalamMovies[17]+"\n"+
                   malayalamMovies[18]+"\n"+
                   malayalamMovies[19]+"\n"+
                   malayalamMovies[20]+"\n"+
                   malayalamMovies[21]+"\n"+
                   malayalamMovies[22]+"\n"+
                   malayalamMovies[23]+"\n"+
                   malayalamMovies[24]+"\n"+
                   malayalamMovies[25]+"\n"+
                   malayalamMovies[26]+"\n"+
                   malayalamMovies[27]+"\n"+
                   malayalamMovies[28]+"\n"+
                   malayalamMovies[29]);	*/
				   
	   /* String kannadaOne = kannadaMovies[0]; System.out.println(kannadaOne);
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
		
String kannadaOne = "KGF: Chapter 1";
String kannadaTwo = "KGF: Chapter 2";
String kannadaThree = "Kantara";
String kannadaFour = "Salar";
String kannadaFive = "Vikrant Rona";
String kannadaSix = "Mufti";
String kannadaSeven = "Tagaru";
String kannadaEight = "Ugram";
String kannadaNine = "UI";
String kannadaTen = "Dasara";
String kannadaEleven = "Bhageera";
String kannadaTwelve = "Hi Nanna";
String kannadaThirteen = "Kurup";
String kannadaFourteen = "Rathnan Prapancha";
String kannadaFifteen = "Thithi";
String kannadaSixteen = "U-Turn";
String kannadaSeventeen = "Kahi";
String kannadaEighteen = "Urvi";
String kannadaNineteen = "Hombanna";
String kannadaTwenty = "Murphy";
String kannadaTwentyOne = "Aana";
String kannadaTwentyTwo = "Beast";
String kannadaTwentyThree = "Katteri";
String kannadaTwentyFour = "Virupaksha";
String kannadaTwentyFive = "The Ghost";
String kannadaTwentySix = "Dia";
String kannadaTwentySeven = "Charlie";
String kannadaTwentyEight = "Love Mocktail";
String kannadaTwentyNine = "Lucia";
String kannadaThirty = "Ranna";

String englishOne = "Enola Holmes";
String englishTwo = "The King";
String englishThree = "My Oxford Year";
String englishFour = "The Guilty";
String englishFive = "The Wonder";
String englishSix = "Don't Look Up";
String englishSeven = "The Irishman";
String englishEight = "Bird Box";
String englishNine = "6 Underground";
String englishTen = "The Thursday Murder Club";
String englishEleven = "The Gray Man";
String englishTwelve = "Heart of Stone";
String englishThirteen = "The Dig";
String englishFourteen = "Outlaw King";
String englishFifteen = "Havoc";
String englishSixteen = "He's the Best";
String englishSeventeen = "Rebecca";
String englishEighteen = "Enola Holmes 2";
String englishNineteen = "Murder Mystery";
String englishTwenty = "Carry On";
String englishTwentyOne = "Joy";
String englishTwentyTwo = "The Electric State";
String englishTwentyThree = "Red Notice";
String englishTwentyFour = "The Life List";
String englishTwentyFive = "The Unforgivable";
String englishTwentySix = "Triple Frontier";
String englishTwentySeven = "Reptile";
String englishTwentyEight = "The Half of It";
String englishTwentyNine = "Extraction";
String englishThirty = "Jay Kelly";

String hindiOne = "Tehran";
String hindiTwo = "Jaat";
String hindiThree = "Dhadak 2";
String hindiFour = "Sector 36";
String hindiFive = "Khufiya";
String hindiSix = "Bheed";
String hindiSeven = "Deva";
String hindiEight = "Do Patti";
String hindiNine = "Major";
String hindiTen = "Jaane Jaan";
String hindiEleven = "Pagglait";
String hindiTwelve = "Guilty";
String hindiThirteen = "Article 15";
String hindiFourteen = "Roohi";
String hindiFifteen = "Raid 2";
String hindiSixteen = "Kathal";
String hindiSeventeen = "Ittefaq";
String hindiEighteen = "Shaitaan";
String hindiNineteen = "Badla";
String hindiTwenty = "Chhaava";
String hindiTwentyOne = "Sikandar";
String hindiTwentyTwo = "Dhamaka";
String hindiTwentyThree = "Jigra";
String hindiTwentyFour = "Ludo";
String hindiTwentyFive = "Maska";
String hindiTwentySix = "War";
String hindiTwentySeven = "Bulbbul";
String hindiTwentyEight = "Mardaani 2";
String hindiTwentyNine = "Animal";
String hindiThirty = "Anek";

String teluguOne = "Premante";
String teluguTwo = "The Girlfriend";
String teluguThree = "Telusu Kada";
String teluguFour = "Little Hearts";
String teluguFive = "Champion";
String teluguSix = "8 Vasantalu";
String teluguSeven = "Court";
String teluguEight = "Kingdom";
String teluguNine = "Thammudu";
String teluguTen = "Thandel";
String teluguEleven = "Jersey";
String teluguTwelve = "Rangasthalam";
String teluguThirteen = "Dear Comrade";
String teluguFourteen = "Maharshi";
String teluguFifteen = "Bharat Ane Nenu";
String teluguSixteen = "KGF Chapter 1";
String teluguSeventeen = "KGF Chapter 2";
String teluguEighteen = "Chatrapathi";
String teluguNineteen = "Athadu";
String teluguTwenty = "Pokiri";
String teluguTwentyOne = "Temper";
String teluguTwentyTwo = "Julayi";
String teluguTwentyThree = "Gabbar Singh";
String teluguTwentyFour = "Dookudu";
String teluguTwentyFive = "Khaidi No 150";
String teluguTwentySix = "Oopiri";
String teluguTwentySeven = "Geetha Govindam";
String teluguTwentyEight = "Hello";
String teluguTwentyNine = "Acharya";
String teluguThirty = "Vikramarkudu";

String malayalamOne = "Drishyam";
String malayalamTwo = "Premam";
String malayalamThree = "Lucifer";
String malayalamFour = "Pulimurugan";
String malayalamFive = "Bangalore Days";
String malayalamSix = "Kumbalangi Nights";
String malayalamSeven = "Jana Gana Mana";
String malayalamEight = "Ayyappanum Koshiyum";
String malayalamNine = "Minnal Murali";
String malayalamTen = "2018";
String malayalamEleven = "Neru";
String malayalamTwelve = "Rorschach";
String malayalamThirteen = "Trance";
String malayalamFourteen = "Jallikattu";
String malayalamFifteen = "The Great Indian Kitchen";
String malayalamSixteen = "Anjaam Pathiraa";
String malayalamSeventeen = "Nayattu";
String malayalamEighteen = "Charlie";
String malayalamNineteen = "Ustad Hotel";
String malayalamTwenty = "Take Off";
String malayalamTwentyOne = "Oppam";
String malayalamTwentyTwo = "Ishq";
String malayalamTwentyThree = "Android Kunjappan";
String malayalamTwentyFour = "Kurup";
String malayalamTwentyFive = "Bheeshma Parvam";
String malayalamTwentySix = "CBI 5";
String malayalamTwentySeven = "Thallumaala";
String malayalamTwentyEight = "Malik";
String malayalamTwentyNine = "Kaathal";
String malayalamThirty = "Home";

String tamilOne = "Kaantha";
String tamilTwo = "Aaryan";
String tamilThree = "Dude";
String tamilFour = "Dear";
String tamilFive = "Maareesan";
String tamilSix = "Visaranai";
String tamilSeven = "Theera Kaadhal";
String tamilEight = "Thug Life";
String tamilNine = "Perusu";
String tamilTen = "Oho Enthan Baby";
String tamilEleven = "Sinam";
String tamilTwelve = "Sillu Karuppatti";
String tamilThirteen = "Good Bad Ugly";
String tamilFourteen = "Retro";
String tamilFifteen = "Maharaj";
String tamilSixteen = "Vaathi";
String tamilSeventeen = "Meiyazhagan";
String tamilEighteen = "Enthiran";
String tamilNineteen = "2.0";
String tamilTwenty = "Vikram";
String tamilTwentyOne = "Master";
String tamilTwentyTwo = "Jailer";
String tamilTwentyThree = "Leo";
String tamilTwentyFour = "Bigil";
String tamilTwentyFive = "Kaithi";
String tamilTwentySix = "Asuran";
String tamilTwentySeven = "Viswasam";
String tamilTwentyEight = "Petta";
String tamilTwentyNine = "Mersal";
String tamilThirty = "Theri";
String tamilThirtyOne = "Nniyan";
String tamilThirtyTwo = "Ghajini";
String tamilThirtyThree = "Sivaji";
String tamilThirtyFour = "Kabali";
String tamilThirtyFive = "Darbar";
String tamilThirtySix = "Ratsasan";
String tamilThirtySeven = "Soorarai Pottru";
String tamilThirtyEight = "96";
String tamilThirtyNine = "Vada Chennai";
String tamilForty = "Karnan";
String tamilFortyOne = "Ponniyin Selvan 1";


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
		System.out.println(hindiMovie);
*/



}

    static void getLanguages() {
	   for(String language : Movieslanguage){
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
   