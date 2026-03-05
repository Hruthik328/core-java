class Zee5 {
	
	static String serialLanguage[] = {"Kannada", "English", "Telugu", "Tamil", "Malayalam", "Hindi"};

    static String kannadaSerials[] = {
            "Gattimela","Jothe Jotheyali","Satya","Puttakkana Makkalu","Seetha Raama",
            "Bhagya Lakshmi","Kamali","Yaare Nee Mohini","Hitler Kalyana","Ganga",
            "Nammane Yuvarani","Brahmagantu","Radha Kalyana","Nagini","Devayani",
            "Aramane Gili","Mahadevi","Lakshmi Nivasa","Mangala Gowri Maduve",
            "Muddulakshmi","Kannadathi","Sarva Mangala Mangalye","Silli Lalli",
            "Gupta Gamini","Ranganayaki","Shubha Vivaha","Neeli",
            "Chandramukhi","Rama Sakkani Seetha","Sri Vishnu Dashavatara"
        };

    static String englishSerials[] = {
            "The Broken News","Abhay","Duranga","Sunflower","Kaali",
            "Rangbaaz","State of Siege 26/11","Code M","Karenjit Kaur",
            "Fittrat","Bekaaboo","Poison","Jamai 2.0","Naxalbari",
            "Lalbazaar","Qubool Hai 2.0","Never Kiss Your Best Friend",
            "Jeet Ki Zid","The Chargesheet","Black Widows","Fixerr",
            "Smoke","Bombers","Rejctx","Date Gone Wrong",
            "The Married Woman","Mithya","Taish","Kaalchakra","Forbidden Love"
        };

    static String teluguSerials[] = {
            "Prema Entha Madhuram","Kalyana Vaibhogam","Muddha Mandaram",
            "Radhamma Kuthuru","Trinayani","Krishna Tulasi","Ninne Pelladatha",
            "Maate Mantramu","Suryakantham","Kondaveeti Simham",
            "Mana Ambedkar","Rama Sakkani Seetha","Ganga Manga",
            "Swarna Palace","Srinivasa Kalyanam","Mithai Kottu Chittemma",
            "Subhasya Seeghram","Devatha","Inti Guttu","Attarintlo Akka Chellellu",
            "Oohalu Gusagusalade","Agni Pariksha","No 1 Kodalu",
            "Akka Chellellu","Abhishekam","Agnipariksha","Varudhini Parinayam",
            "Karthika Deepam","Pavitra Bandham","Sundarakanda"
        };

    static String tamilSerials[] = {
            "Sembaruthi","Oru Oorla Oru Rajakumari","Yaaradi Nee Mohini",
            "Rajini","Amudhavum Annalakshmiyum","Sathya","Poove Poochoodava",
            "Chinna Poove Mella Pesu","Deivam Thantha Poove",
            "Endrendrum Punnagai","Maari","Thavamai Thavamirundhu",
            "Ninaithale Inikkum","Vidhya No 1","Meenakshi Ponnunga",
            "Peranbu","Karthigai Deepam","Anna","Pandian Stores",
            "Bharathi Kannamma","Roja","Vanathai Pola",
            "Thirumathi Hitler","Mullum Malarum","Arundhathi",
            "Anbe Sivam","Abiyum Naanum","Kalyana Parisu",
            "Chithi 2","Lakshmi Stores"
        };

    static String malayalamSerials[] = {
            "Chembarathi","Neeyum Njanum","Kaiyethum Doorath",
            "Mrs Hitler","Pookalam Varavayi","Kabani",
            "Sathya Enna Penkutty","Vanambadi","Seetha",
            "Ammuvinte Amma","Sumangali Bhava","Ayalathe Sundari",
            "Manam Pole Mangalyam","Pranayini","Bharya",
            "Ente Mathavu","Krishnathulasi","Indulekha",
            "Moonnumani","Parasparam","Sthreepadham",
            "Swathi Nakshatram Chothi","Sundari","Ottachilambu",
            "Nokkethadhoorathu","Ponnambili","Amma",
            "Devi Mahathmyam","Unnimaya","Kudumbavilakku"
        };

    static String hindiSerials[] = {
            "Kumkum Bhagya","Kundali Bhagya","Bhagya Lakshmi",
            "Meet","Pyar Ka Pehla Naam Radha Mohan","Tujhse Hai Raabta",
            "Jamai Raja","Qubool Hai","Jodha Akbar",
            "Pavitra Rishta","Kasamh Se","Yeh Teri Galiyan",
            "Aap Ke Aa Jane Se","Brahmarakshas","Ek Tha Raja Ek Thi Rani",
            "Guddan Tumse Na Ho Payega","Ishq Subhan Allah",
            "Zindagi Ki Mehek","Kaleerein","Saat Phere",
            "Punar Vivah","Hitler Didi","Rab Se Hai Dua",
            "Dil Dhoondta Hai","Jhansi Ki Rani","Service Wali Bahu",
            "Yeh Vaada Raha","Banoo Main Teri Dulhann",
            "Kasam Tere Pyaar Ki","Naagin"
        };

   
    public static void main(String[] args) {

        
		
		
		
		getKannadaSerial();
		
		getEnglishSerial();
		
		getTamilSerial();
		
		getTeluguSerial();
		
		getHindiSerial();
		
		
		
		

        /*String serialLanguage[] = {"Kannada", "English", "Telugu", "Tamil", "Malayalam", "Hindi"};

        String kannadaSerials[] = {
            "Gattimela","Jothe Jotheyali","Satya","Puttakkana Makkalu","Seetha Raama",
            "Bhagya Lakshmi","Kamali","Yaare Nee Mohini","Hitler Kalyana","Ganga",
            "Nammane Yuvarani","Brahmagantu","Radha Kalyana","Nagini","Devayani",
            "Aramane Gili","Mahadevi","Lakshmi Nivasa","Mangala Gowri Maduve",
            "Muddulakshmi","Kannadathi","Sarva Mangala Mangalye","Silli Lalli",
            "Gupta Gamini","Ranganayaki","Shubha Vivaha","Neeli",
            "Chandramukhi","Rama Sakkani Seetha","Sri Vishnu Dashavatara"
        };

        String englishSerials[] = {
            "The Broken News","Abhay","Duranga","Sunflower","Kaali",
            "Rangbaaz","State of Siege 26/11","Code M","Karenjit Kaur",
            "Fittrat","Bekaaboo","Poison","Jamai 2.0","Naxalbari",
            "Lalbazaar","Qubool Hai 2.0","Never Kiss Your Best Friend",
            "Jeet Ki Zid","The Chargesheet","Black Widows","Fixerr",
            "Smoke","Bombers","Rejctx","Date Gone Wrong",
            "The Married Woman","Mithya","Taish","Kaalchakra","Forbidden Love"
        };

        String teluguSerials[] = {
            "Prema Entha Madhuram","Kalyana Vaibhogam","Muddha Mandaram",
            "Radhamma Kuthuru","Trinayani","Krishna Tulasi","Ninne Pelladatha",
            "Maate Mantramu","Suryakantham","Kondaveeti Simham",
            "Mana Ambedkar","Rama Sakkani Seetha","Ganga Manga",
            "Swarna Palace","Srinivasa Kalyanam","Mithai Kottu Chittemma",
            "Subhasya Seeghram","Devatha","Inti Guttu","Attarintlo Akka Chellellu",
            "Oohalu Gusagusalade","Agni Pariksha","No 1 Kodalu",
            "Akka Chellellu","Abhishekam","Agnipariksha","Varudhini Parinayam",
            "Karthika Deepam","Pavitra Bandham","Sundarakanda"
        };

        String tamilSerials[] = {
            "Sembaruthi","Oru Oorla Oru Rajakumari","Yaaradi Nee Mohini",
            "Rajini","Amudhavum Annalakshmiyum","Sathya","Poove Poochoodava",
            "Chinna Poove Mella Pesu","Deivam Thantha Poove",
            "Endrendrum Punnagai","Maari","Thavamai Thavamirundhu",
            "Ninaithale Inikkum","Vidhya No 1","Meenakshi Ponnunga",
            "Peranbu","Karthigai Deepam","Anna","Pandian Stores",
            "Bharathi Kannamma","Roja","Vanathai Pola",
            "Thirumathi Hitler","Mullum Malarum","Arundhathi",
            "Anbe Sivam","Abiyum Naanum","Kalyana Parisu",
            "Chithi 2","Lakshmi Stores"
        };

        String malayalamSerials[] = {
            "Chembarathi","Neeyum Njanum","Kaiyethum Doorath",
            "Mrs Hitler","Pookalam Varavayi","Kabani",
            "Sathya Enna Penkutty","Vanambadi","Seetha",
            "Ammuvinte Amma","Sumangali Bhava","Ayalathe Sundari",
            "Manam Pole Mangalyam","Pranayini","Bharya",
            "Ente Mathavu","Krishnathulasi","Indulekha",
            "Moonnumani","Parasparam","Sthreepadham",
            "Swathi Nakshatram Chothi","Sundari","Ottachilambu",
            "Nokkethadhoorathu","Ponnambili","Amma",
            "Devi Mahathmyam","Unnimaya","Kudumbavilakku"
        };

        String hindiSerials[] = {
            "Kumkum Bhagya","Kundali Bhagya","Bhagya Lakshmi",
            "Meet","Pyar Ka Pehla Naam Radha Mohan","Tujhse Hai Raabta",
            "Jamai Raja","Qubool Hai","Jodha Akbar",
            "Pavitra Rishta","Kasamh Se","Yeh Teri Galiyan",
            "Aap Ke Aa Jane Se","Brahmarakshas","Ek Tha Raja Ek Thi Rani",
            "Guddan Tumse Na Ho Payega","Ishq Subhan Allah",
            "Zindagi Ki Mehek","Kaleerein","Saat Phere",
            "Punar Vivah","Hitler Didi","Rab Se Hai Dua",
            "Dil Dhoondta Hai","Jhansi Ki Rani","Service Wali Bahu",
            "Yeh Vaada Raha","Banoo Main Teri Dulhann",
            "Kasam Tere Pyaar Ki","Naagin"
        };

        System.out.println("Welcome to " + ottName);
        

        System.out.println(serialLanguage[0]);
        System.out.println(serialLanguage[1]);
        System.out.println(serialLanguage[2]);
        System.out.println(serialLanguage[3]);
        System.out.println(serialLanguage[4]);
        System.out.println(serialLanguage[5]);

        /*System.out.println(kannadaSerials[0]);  
		System.out.println(kannadaSerials[1]);
        System.out.println(kannadaSerials[2]);  
		System.out.println(kannadaSerials[3]);
        System.out.println(kannadaSerials[4]);  
		System.out.println(kannadaSerials[5]);
        System.out.println(kannadaSerials[6]);  
		System.out.println(kannadaSerials[7]);
        System.out.println(kannadaSerials[8]);  
		System.out.println(kannadaSerials[9]);
        System.out.println(kannadaSerials[10]); 
		System.out.println(kannadaSerials[11]);
        System.out.println(kannadaSerials[12]); 
		System.out.println(kannadaSerials[13]);
        System.out.println(kannadaSerials[14]); 
		System.out.println(kannadaSerials[15]);
        System.out.println(kannadaSerials[16]); 
		System.out.println(kannadaSerials[17]);
        System.out.println(kannadaSerials[18]); 
		System.out.println(kannadaSerials[19]);
        System.out.println(kannadaSerials[20]); 
		System.out.println(kannadaSerials[21]);
        System.out.println(kannadaSerials[22]); 
		System.out.println(kannadaSerials[23]);
        System.out.println(kannadaSerials[24]); 
		System.out.println(kannadaSerials[25]);
        System.out.println(kannadaSerials[26]); 
		System.out.println(kannadaSerials[27]);
        System.out.println(kannadaSerials[28]); 
		System.out.println(kannadaSerials[29]);

        System.out.println(englishSerials[0]);  
		System.out.println(englishSerials[1]);
        System.out.println(englishSerials[2]);  
		System.out.println(englishSerials[3]);
        System.out.println(englishSerials[4]);  
		System.out.println(englishSerials[5]);
        System.out.println(englishSerials[6]);  
		System.out.println(englishSerials[7]);
        System.out.println(englishSerials[8]);  
		System.out.println(englishSerials[9]);
        System.out.println(englishSerials[10]); 
		System.out.println(englishSerials[11]);
        System.out.println(englishSerials[12]); 
		System.out.println(englishSerials[13]);
        System.out.println(englishSerials[14]); 
		System.out.println(englishSerials[15]);
        System.out.println(englishSerials[16]); 
		System.out.println(englishSerials[17]);
        System.out.println(englishSerials[18]); 
		System.out.println(englishSerials[19]);
        System.out.println(englishSerials[20]); 
		System.out.println(englishSerials[21]);
        System.out.println(englishSerials[22]); 
		System.out.println(englishSerials[23]);
        System.out.println(englishSerials[24]); 
		System.out.println(englishSerials[25]);
        System.out.println(englishSerials[26]); 
		System.out.println(englishSerials[27]);
        System.out.println(englishSerials[28]); 
        System.out.println(englishSerials[29]);

        System.out.println(teluguSerials[0]);  
		System.out.println(teluguSerials[1]);
        System.out.println(teluguSerials[2]); 
		System.out.println(teluguSerials[3]);
        System.out.println(teluguSerials[4]);  
		System.out.println(teluguSerials[5]);
        System.out.println(teluguSerials[6]);  
		System.out.println(teluguSerials[7]);
        System.out.println(teluguSerials[8]);  
		System.out.println(teluguSerials[9]);
        System.out.println(teluguSerials[10]); 
		System.out.println(teluguSerials[11]);
        System.out.println(teluguSerials[12]); 
		System.out.println(teluguSerials[13]);
        System.out.println(teluguSerials[14]); 
		System.out.println(teluguSerials[15]);
        System.out.println(teluguSerials[16]); 
		System.out.println(teluguSerials[17]);
        System.out.println(teluguSerials[18]); 
		System.out.println(teluguSerials[19]);
        System.out.println(teluguSerials[20]); 
		System.out.println(teluguSerials[21]);
        System.out.println(teluguSerials[22]);
		System.out.println(teluguSerials[23]);
        System.out.println(teluguSerials[24]); 
		System.out.println(teluguSerials[25]);
        System.out.println(teluguSerials[26]); 
		System.out.println(teluguSerials[27]);
        System.out.println(teluguSerials[28]); 
		System.out.println(teluguSerials[29]);

        System.out.println(tamilSerials[0]);  
		System.out.println(tamilSerials[1]);
        System.out.println(tamilSerials[2]);  
		System.out.println(tamilSerials[3]);
        System.out.println(tamilSerials[4]);  
		System.out.println(tamilSerials[5]);
        System.out.println(tamilSerials[6]);  
		System.out.println(tamilSerials[7]);
        System.out.println(tamilSerials[8]); 
		System.out.println(tamilSerials[9]);
        System.out.println(tamilSerials[10]); 
		System.out.println(tamilSerials[11]);
        System.out.println(tamilSerials[12]); 
		System.out.println(tamilSerials[13]);
        System.out.println(tamilSerials[14]); 
		System.out.println(tamilSerials[15]);
        System.out.println(tamilSerials[16]); 
		System.out.println(tamilSerials[17]);
        System.out.println(tamilSerials[18]); 
		System.out.println(tamilSerials[19]);
        System.out.println(tamilSerials[20]); 
		System.out.println(tamilSerials[21]);
        System.out.println(tamilSerials[22]); 
		System.out.println(tamilSerials[23]);
        System.out.println(tamilSerials[24]); 
		System.out.println(tamilSerials[25]);
        System.out.println(tamilSerials[26]); 
		System.out.println(tamilSerials[27]);
        System.out.println(tamilSerials[28]); 
		System.out.println(tamilSerials[29]);

        System.out.println(malayalamSerials[0]);  
		System.out.println(malayalamSerials[1]);
        System.out.println(malayalamSerials[2]);  
		System.out.println(malayalamSerials[3]);
        System.out.println(malayalamSerials[4]);  
		System.out.println(malayalamSerials[5]);
        System.out.println(malayalamSerials[6]);  
		System.out.println(malayalamSerials[7]);
        System.out.println(malayalamSerials[8]);  
		System.out.println(malayalamSerials[9]);
        System.out.println(malayalamSerials[10]); 
		System.out.println(malayalamSerials[11]);
        System.out.println(malayalamSerials[12]); 
		System.out.println(malayalamSerials[13]);
        System.out.println(malayalamSerials[14]); 
		System.out.println(malayalamSerials[15]);
        System.out.println(malayalamSerials[16]); 
		System.out.println(malayalamSerials[17]);
        System.out.println(malayalamSerials[18]); 
		System.out.println(malayalamSerials[19]);
        System.out.println(malayalamSerials[20]); 
		System.out.println(malayalamSerials[21]);
        System.out.println(malayalamSerials[22]); 
		System.out.println(malayalamSerials[23]);
        System.out.println(malayalamSerials[24]); 
		System.out.println(malayalamSerials[25]);
        System.out.println(malayalamSerials[26]);
		System.out.println(malayalamSerials[27]);
        System.out.println(malayalamSerials[28]); 
		System.out.println(malayalamSerials[29]);

        System.out.println(hindiSerials[0]);  
		System.out.println(hindiSerials[1]);
        System.out.println(hindiSerials[2]);  
		System.out.println(hindiSerials[3]);
        System.out.println(hindiSerials[4]);  
		System.out.println(hindiSerials[5]);
        System.out.println(hindiSerials[6]);  
		System.out.println(hindiSerials[7]);
        System.out.println(hindiSerials[8]);  
		System.out.println(hindiSerials[9]);
        System.out.println(hindiSerials[10]); 
		System.out.println(hindiSerials[11]);
        System.out.println(hindiSerials[12]); 
		System.out.println(hindiSerials[13]);
        System.out.println(hindiSerials[14]); 
		System.out.println(hindiSerials[15]);
        System.out.println(hindiSerials[16]); 
		System.out.println(hindiSerials[17]);
        System.out.println(hindiSerials[18]); 
		System.out.println(hindiSerials[19]);
        System.out.println(hindiSerials[20]); 
		System.out.println(hindiSerials[21]);
        System.out.println(hindiSerials[22]); 
		System.out.println(hindiSerials[23]);
        System.out.println(hindiSerials[24]); 
		System.out.println(hindiSerials[25]);
        System.out.println(hindiSerials[26]); 
		System.out.println(hindiSerials[27]);
        System.out.println(hindiSerials[28]); 
		System.out.println(hindiSerials[29]);
		
		
		        // Kannada Serial External References
        String kannadaOne = kannadaSerials[0]; System.out.println(kannadaOne);
        String kannadaTwo = kannadaSerials[1]; System.out.println(kannadaTwo);
        String kannadaThree = kannadaSerials[2]; System.out.println(kannadaThree);
        String kannadaFour = kannadaSerials[3]; System.out.println(kannadaFour);
        String kannadaFive = kannadaSerials[4]; System.out.println(kannadaFive);
        String kannadaSix = kannadaSerials[5]; System.out.println(kannadaSix);
        String kannadaSeven = kannadaSerials[6]; System.out.println(kannadaSeven);
        String kannadaEight = kannadaSerials[7]; System.out.println(kannadaEight);
        String kannadaNine = kannadaSerials[8]; System.out.println(kannadaNine);
        String kannadaTen = kannadaSerials[9]; System.out.println(kannadaTen);
        String kannadaEleven = kannadaSerials[10]; System.out.println(kannadaEleven);
        String kannadaTwelve = kannadaSerials[11]; System.out.println(kannadaTwelve);
        String kannadaThirteen = kannadaSerials[12]; System.out.println(kannadaThirteen);
        String kannadaFourteen = kannadaSerials[13]; System.out.println(kannadaFourteen);
        String kannadaFifteen = kannadaSerials[14]; System.out.println(kannadaFifteen);
        String kannadaSixteen = kannadaSerials[15]; System.out.println(kannadaSixteen);
        String kannadaSeventeen = kannadaSerials[16]; System.out.println(kannadaSeventeen);
        String kannadaEighteen = kannadaSerials[17]; System.out.println(kannadaEighteen);
        String kannadaNineteen = kannadaSerials[18]; System.out.println(kannadaNineteen);
        String kannadaTwenty = kannadaSerials[19]; System.out.println(kannadaTwenty);
        String kannadaTwentyOne = kannadaSerials[20]; System.out.println(kannadaTwentyOne);
        String kannadaTwentyTwo = kannadaSerials[21]; System.out.println(kannadaTwentyTwo);
        String kannadaTwentyThree = kannadaSerials[22]; System.out.println(kannadaTwentyThree);
        String kannadaTwentyFour = kannadaSerials[23]; System.out.println(kannadaTwentyFour);
        String kannadaTwentyFive = kannadaSerials[24]; System.out.println(kannadaTwentyFive);
        String kannadaTwentySix = kannadaSerials[25]; System.out.println(kannadaTwentySix);
        String kannadaTwentySeven = kannadaSerials[26]; System.out.println(kannadaTwentySeven);
        String kannadaTwentyEight = kannadaSerials[27]; System.out.println(kannadaTwentyEight);
        String kannadaTwentyNine = kannadaSerials[28]; System.out.println(kannadaTwentyNine);
        String kannadaThirty = kannadaSerials[29]; System.out.println(kannadaThirty);

        // English Serial External References
        String englishOne = englishSerials[0]; System.out.println(englishOne);
        String englishTwo = englishSerials[1]; System.out.println(englishTwo);
        String englishThree = englishSerials[2]; System.out.println(englishThree);
        String englishFour = englishSerials[3]; System.out.println(englishFour);
        String englishFive = englishSerials[4]; System.out.println(englishFive);
        String englishSix = englishSerials[5]; System.out.println(englishSix);
        String englishSeven = englishSerials[6]; System.out.println(englishSeven);
        String englishEight = englishSerials[7]; System.out.println(englishEight);
        String englishNine = englishSerials[8]; System.out.println(englishNine);
        String englishTen = englishSerials[9]; System.out.println(englishTen);
        String englishEleven = englishSerials[10]; System.out.println(englishEleven);
        String englishTwelve = englishSerials[11]; System.out.println(englishTwelve);
        String englishThirteen = englishSerials[12]; System.out.println(englishThirteen);
        String englishFourteen = englishSerials[13]; System.out.println(englishFourteen);
        String englishFifteen = englishSerials[14]; System.out.println(englishFifteen);
        String englishSixteen = englishSerials[15]; System.out.println(englishSixteen);
        String englishSeventeen = englishSerials[16]; System.out.println(englishSeventeen);
        String englishEighteen = englishSerials[17]; System.out.println(englishEighteen);
        String englishNineteen = englishSerials[18]; System.out.println(englishNineteen);
        String englishTwenty = englishSerials[19]; System.out.println(englishTwenty);
        String englishTwentyOne = englishSerials[20]; System.out.println(englishTwentyOne);
        String englishTwentyTwo = englishSerials[21]; System.out.println(englishTwentyTwo);
        String englishTwentyThree = englishSerials[22]; System.out.println(englishTwentyThree);
        String englishTwentyFour = englishSerials[23]; System.out.println(englishTwentyFour);
        String englishTwentyFive = englishSerials[24]; System.out.println(englishTwentyFive);
        String englishTwentySix = englishSerials[25]; System.out.println(englishTwentySix);
        String englishTwentySeven = englishSerials[26]; System.out.println(englishTwentySeven);
        String englishTwentyEight = englishSerials[27]; System.out.println(englishTwentyEight);
        String englishTwentyNine = englishSerials[28]; System.out.println(englishTwentyNine);
        String englishThirty = englishSerials[29]; System.out.println(englishThirty);

        // Telugu Serial External References
        String teluguOne = teluguSerials[0]; System.out.println(teluguOne);
        String teluguTwo = teluguSerials[1]; System.out.println(teluguTwo);
        String teluguThree = teluguSerials[2]; System.out.println(teluguThree);
        String teluguFour = teluguSerials[3]; System.out.println(teluguFour);
        String teluguFive = teluguSerials[4]; System.out.println(teluguFive);
        String teluguSix = teluguSerials[5]; System.out.println(teluguSix);
        String teluguSeven = teluguSerials[6]; System.out.println(teluguSeven);
        String teluguEight = teluguSerials[7]; System.out.println(teluguEight);
        String teluguNine = teluguSerials[8]; System.out.println(teluguNine);
        String teluguTen = teluguSerials[9]; System.out.println(teluguTen);
        String teluguEleven = teluguSerials[10]; System.out.println(teluguEleven);
        String teluguTwelve = teluguSerials[11]; System.out.println(teluguTwelve);
        String teluguThirteen = teluguSerials[12]; System.out.println(teluguThirteen);
        String teluguFourteen = teluguSerials[13]; System.out.println(teluguFourteen);
        String teluguFifteen = teluguSerials[14]; System.out.println(teluguFifteen);
        String teluguSixteen = teluguSerials[15]; System.out.println(teluguSixteen);
        String teluguSeventeen = teluguSerials[16]; System.out.println(teluguSeventeen);
        String teluguEighteen = teluguSerials[17]; System.out.println(teluguEighteen);
        String teluguNineteen = teluguSerials[18]; System.out.println(teluguNineteen);
        String teluguTwenty = teluguSerials[19]; System.out.println(teluguTwenty);
        String teluguTwentyOne = teluguSerials[20]; System.out.println(teluguTwentyOne);
        String teluguTwentyTwo = teluguSerials[21]; System.out.println(teluguTwentyTwo);
        String teluguTwentyThree = teluguSerials[22]; System.out.println(teluguTwentyThree);
        String teluguTwentyFour = teluguSerials[23]; System.out.println(teluguTwentyFour);
        String teluguTwentyFive = teluguSerials[24]; System.out.println(teluguTwentyFive);
        String teluguTwentySix = teluguSerials[25]; System.out.println(teluguTwentySix);
        String teluguTwentySeven = teluguSerials[26]; System.out.println(teluguTwentySeven);
        String teluguTwentyEight = teluguSerials[27]; System.out.println(teluguTwentyEight);
        String teluguTwentyNine = teluguSerials[28]; System.out.println(teluguTwentyNine);
        String teluguThirty = teluguSerials[29]; System.out.println(teluguThirty);

        // Tamil Serial External References
        String tamilOne = tamilSerials[0]; System.out.println(tamilOne);
        String tamilTwo = tamilSerials[1]; System.out.println(tamilTwo);
        String tamilThree = tamilSerials[2]; System.out.println(tamilThree);
        String tamilFour = tamilSerials[3]; System.out.println(tamilFour);
        String tamilFive = tamilSerials[4]; System.out.println(tamilFive);
        String tamilSix = tamilSerials[5]; System.out.println(tamilSix);
        String tamilSeven = tamilSerials[6]; System.out.println(tamilSeven);
        String tamilEight = tamilSerials[7]; System.out.println(tamilEight);
        String tamilNine = tamilSerials[8]; System.out.println(tamilNine);
        String tamilTen = tamilSerials[9]; System.out.println(tamilTen);
        String tamilEleven = tamilSerials[10]; System.out.println(tamilEleven);
        String tamilTwelve = tamilSerials[11]; System.out.println(tamilTwelve);
        String tamilThirteen = tamilSerials[12]; System.out.println(tamilThirteen);
        String tamilFourteen = tamilSerials[13]; System.out.println(tamilFourteen);
        String tamilFifteen = tamilSerials[14]; System.out.println(tamilFifteen);
        String tamilSixteen = tamilSerials[15]; System.out.println(tamilSixteen);
        String tamilSeventeen = tamilSerials[16]; System.out.println(tamilSeventeen);
        String tamilEighteen = tamilSerials[17]; System.out.println(tamilEighteen);
        String tamilNineteen = tamilSerials[18]; System.out.println(tamilNineteen);
        String tamilTwenty = tamilSerials[19]; System.out.println(tamilTwenty);
        String tamilTwentyOne = tamilSerials[20]; System.out.println(tamilTwentyOne);
        String tamilTwentyTwo = tamilSerials[21]; System.out.println(tamilTwentyTwo);
        String tamilTwentyThree = tamilSerials[22]; System.out.println(tamilTwentyThree);
        String tamilTwentyFour = tamilSerials[23]; System.out.println(tamilTwentyFour);
        String tamilTwentyFive = tamilSerials[24]; System.out.println(tamilTwentyFive);
        String tamilTwentySix = tamilSerials[25]; System.out.println(tamilTwentySix);
        String tamilTwentySeven = tamilSerials[26]; System.out.println(tamilTwentySeven);
        String tamilTwentyEight = tamilSerials[27]; System.out.println(tamilTwentyEight);
        String tamilTwentyNine = tamilSerials[28]; System.out.println(tamilTwentyNine);
        String tamilThirty = tamilSerials[29]; System.out.println(tamilThirty);

        // Malayalam Serial External References
        String malayalamOne = malayalamSerials[0]; System.out.println(malayalamOne);
        String malayalamTwo = malayalamSerials[1]; System.out.println(malayalamTwo);
        String malayalamThree = malayalamSerials[2]; System.out.println(malayalamThree);
        String malayalamFour = malayalamSerials[3]; System.out.println(malayalamFour);
        String malayalamFive = malayalamSerials[4]; System.out.println(malayalamFive);
        String malayalamSix = malayalamSerials[5]; System.out.println(malayalamSix);
        String malayalamSeven = malayalamSerials[6]; System.out.println(malayalamSeven);
        String malayalamEight = malayalamSerials[7]; System.out.println(malayalamEight);
        String malayalamNine = malayalamSerials[8]; System.out.println(malayalamNine);
        String malayalamTen = malayalamSerials[9]; System.out.println(malayalamTen);
        String malayalamEleven = malayalamSerials[10]; System.out.println(malayalamEleven);
        String malayalamTwelve = malayalamSerials[11]; System.out.println(malayalamTwelve);
        String malayalamThirteen = malayalamSerials[12]; System.out.println(malayalamThirteen);
        String malayalamFourteen = malayalamSerials[13]; System.out.println(malayalamFourteen);
        String malayalamFifteen = malayalamSerials[14]; System.out.println(malayalamFifteen);
        String malayalamSixteen = malayalamSerials[15]; System.out.println(malayalamSixteen);
        String malayalamSeventeen = malayalamSerials[16]; System.out.println(malayalamSeventeen);
        String malayalamEighteen = malayalamSerials[17]; System.out.println(malayalamEighteen);
        String malayalamNineteen = malayalamSerials[18]; System.out.println(malayalamNineteen);
        String malayalamTwenty = malayalamSerials[19]; System.out.println(malayalamTwenty);
        String malayalamTwentyOne = malayalamSerials[20]; System.out.println(malayalamTwentyOne);
        String malayalamTwentyTwo = malayalamSerials[21]; System.out.println(malayalamTwentyTwo);
        String malayalamTwentyThree = malayalamSerials[22]; System.out.println(malayalamTwentyThree);
        String malayalamTwentyFour = malayalamSerials[23]; System.out.println(malayalamTwentyFour);
        String malayalamTwentyFive = malayalamSerials[24]; System.out.println(malayalamTwentyFive);
        String malayalamTwentySix = malayalamSerials[25]; System.out.println(malayalamTwentySix);
        String malayalamTwentySeven = malayalamSerials[26]; System.out.println(malayalamTwentySeven);
        String malayalamTwentyEight = malayalamSerials[27]; System.out.println(malayalamTwentyEight);
        String malayalamTwentyNine = malayalamSerials[28]; System.out.println(malayalamTwentyNine);
        String malayalamThirty = malayalamSerials[29]; System.out.println(malayalamThirty);

        // Hindi Serial External References
        String hindiOne = hindiSerials[0]; System.out.println(hindiOne);
        String hindiTwo = hindiSerials[1]; System.out.println(hindiTwo);
        String hindiThree = hindiSerials[2]; System.out.println(hindiThree);
        String hindiFour = hindiSerials[3]; System.out.println(hindiFour);
        String hindiFive = hindiSerials[4]; System.out.println(hindiFive);
        String hindiSix = hindiSerials[5]; System.out.println(hindiSix);
        String hindiSeven = hindiSerials[6]; System.out.println(hindiSeven);
        String hindiEight = hindiSerials[7]; System.out.println(hindiEight);
        String hindiNine = hindiSerials[8]; System.out.println(hindiNine);
        String hindiTen = hindiSerials[9]; System.out.println(hindiTen);
        String hindiEleven = hindiSerials[10]; System.out.println(hindiEleven);
        String hindiTwelve = hindiSerials[11]; System.out.println(hindiTwelve);
        String hindiThirteen = hindiSerials[12]; System.out.println(hindiThirteen);
        String hindiFourteen = hindiSerials[13]; System.out.println(hindiFourteen);
        String hindiFifteen = hindiSerials[14]; System.out.println(hindiFifteen);
        String hindiSixteen = hindiSerials[15]; System.out.println(hindiSixteen);
        String hindiSeventeen = hindiSerials[16]; System.out.println(hindiSeventeen);
        String hindiEighteen = hindiSerials[17]; System.out.println(hindiEighteen);
        String hindiNineteen = hindiSerials[18]; System.out.println(hindiNineteen);
        String hindiTwenty = hindiSerials[19]; System.out.println(hindiTwenty);
        String hindiTwentyOne = hindiSerials[20]; System.out.println(hindiTwentyOne);
        String hindiTwentyTwo = hindiSerials[21]; System.out.println(hindiTwentyTwo);
        String hindiTwentyThree = hindiSerials[22]; System.out.println(hindiTwentyThree);
        String hindiTwentyFour = hindiSerials[23]; System.out.println(hindiTwentyFour);
        String hindiTwentyFive = hindiSerials[24]; System.out.println(hindiTwentyFive);
        String hindiTwentySix = hindiSerials[25]; System.out.println(hindiTwentySix);
        String hindiTwentySeven = hindiSerials[26]; System.out.println(hindiTwentySeven);
        String hindiTwentyEight = hindiSerials[27]; System.out.println(hindiTwentyEight);
        String hindiTwentyNine = hindiSerials[28]; System.out.println(hindiTwentyNine);
        String hindiThirty = hindiSerials[29]; System.out.println(hindiThirty);
		
		
		String kannadaSerialOne = "Gattimela";
String kannadaSerialTwo = "Jothe Jotheyali";
String kannadaSerialThree = "Satya";
String kannadaSerialFour = "Puttakkana Makkalu";
String kannadaSerialFive = "Seetha Raama";
String kannadaSerialSix = "Bhagya Lakshmi";
String kannadaSerialSeven = "Kamali";
String kannadaSerialEight = "Yaare Nee Mohini";
String kannadaSerialNine = "Hitler Kalyana";
String kannadaSerialTen = "Ganga";
String kannadaSerialEleven = "Nammane Yuvarani";
String kannadaSerialTwelve = "Brahmagantu";
String kannadaSerialThirteen = "Radha Kalyana";
String kannadaSerialFourteen = "Nagini";
String kannadaSerialFifteen = "Devayani";
String kannadaSerialSixteen = "Aramane Gili";
String kannadaSerialSeventeen = "Mahadevi";
String kannadaSerialEighteen = "Lakshmi Nivasa";
String kannadaSerialNineteen = "Mangala Gowri Maduve";
String kannadaSerialTwenty = "Muddulakshmi";
String kannadaSerialTwentyOne = "Kannadathi";
String kannadaSerialTwentyTwo = "Sarva Mangala Mangalye";
String kannadaSerialTwentyThree = "Silli Lalli";
String kannadaSerialTwentyFour = "Gupta Gamini";
String kannadaSerialTwentyFive = "Ranganayaki";
String kannadaSerialTwentySix = "Shubha Vivaha";
String kannadaSerialTwentySeven = "Neeli";
String kannadaSerialTwentyEight = "Chandramukhi";
String kannadaSerialTwentyNine = "Rama Sakkani Seetha";
String kannadaSerialThirty = "Sri Vishnu Dashavatara";

String englishSerialOne = "The Broken News";
String englishSerialTwo = "Abhay";
String englishSerialThree = "Duranga";
String englishSerialFour = "Sunflower";
String englishSerialFive = "Kaali";
String englishSerialSix = "Rangbaaz";
String englishSerialSeven = "State of Siege 26/11";
String englishSerialEight = "Code M";
String englishSerialNine = "Karenjit Kaur";
String englishSerialTen = "Fittrat";
String englishSerialEleven = "Bekaaboo";
String englishSerialTwelve = "Poison";
String englishSerialThirteen = "Jamai 2.0";
String englishSerialFourteen = "Naxalbari";
String englishSerialFifteen = "Lalbazaar";
String englishSerialSixteen = "Qubool Hai 2.0";
String englishSerialSeventeen = "Never Kiss Your Best Friend";
String englishSerialEighteen = "Jeet Ki Zid";
String englishSerialNineteen = "The Chargesheet";
String englishSerialTwenty = "Black Widows";
String englishSerialTwentyOne = "Fixerr";
String englishSerialTwentyTwo = "Smoke";
String englishSerialTwentyThree = "Bombers";
String englishSerialTwentyFour = "Rejctx";
String englishSerialTwentyFive = "Date Gone Wrong";
String englishSerialTwentySix = "The Married Woman";
String englishSerialTwentySeven = "Mithya";
String englishSerialTwentyEight = "Taish";
String englishSerialTwentyNine = "Kaalchakra";
String englishSerialThirty = "Forbidden Love";

String teluguSerialOne = "Prema Entha Madhuram";
String teluguSerialTwo = "Kalyana Vaibhogam";
String teluguSerialThree = "Muddha Mandaram";
String teluguSerialFour = "Radhamma Kuthuru";
String teluguSerialFive = "Trinayani";
String teluguSerialSix = "Krishna Tulasi";
String teluguSerialSeven = "Ninne Pelladatha";
String teluguSerialEight = "Maate Mantramu";
String teluguSerialNine = "Suryakantham";
String teluguSerialTen = "Kondaveeti Simham";
String teluguSerialEleven = "Mana Ambedkar";
String teluguSerialTwelve = "Rama Sakkani Seetha";
String teluguSerialThirteen = "Ganga Manga";
String teluguSerialFourteen = "Swarna Palace";
String teluguSerialFifteen = "Srinivasa Kalyanam";
String teluguSerialSixteen = "Mithai Kottu Chittemma";
String teluguSerialSeventeen = "Subhasya Seeghram";
String teluguSerialEighteen = "Devatha";
String teluguSerialNineteen = "Inti Guttu";
String teluguSerialTwenty = "Attarintlo Akka Chellellu";
String teluguSerialTwentyOne = "Oohalu Gusagusalade";
String teluguSerialTwentyTwo = "Agni Pariksha";
String teluguSerialTwentyThree = "No 1 Kodalu";
String teluguSerialTwentyFour = "Akka Chellellu";
String teluguSerialTwentyFive = "Abhishekam";
String teluguSerialTwentySix = "Agnipariksha";
String teluguSerialTwentySeven = "Varudhini Parinayam";
String teluguSerialTwentyEight = "Karthika Deepam";
String teluguSerialTwentyNine = "Pavitra Bandham";
String teluguSerialThirty = "Sundarakanda";

String tamilSerialOne = "Sembaruthi";
String tamilSerialTwo = "Oru Oorla Oru Rajakumari";
String tamilSerialThree = "Yaaradi Nee Mohini";
String tamilSerialFour = "Rajini";
String tamilSerialFive = "Amudhavum Annalakshmiyum";
String tamilSerialSix = "Sathya";
String tamilSerialSeven = "Poove Poochoodava";
String tamilSerialEight = "Chinna Poove Mella Pesu";
String tamilSerialNine = "Deivam Thantha Poove";
String tamilSerialTen = "Endrendrum Punnagai";
String tamilSerialEleven = "Maari";
String tamilSerialTwelve = "Thavamai Thavamirundhu";
String tamilSerialThirteen = "Ninaithale Inikkum";
String tamilSerialFourteen = "Vidhya No 1";
String tamilSerialFifteen = "Meenakshi Ponnunga";
String tamilSerialSixteen = "Peranbu";
String tamilSerialSeventeen = "Karthigai Deepam";
String tamilSerialEighteen = "Anna";
String tamilSerialNineteen = "Pandian Stores";
String tamilSerialTwenty = "Bharathi Kannamma";
String tamilSerialTwentyOne = "Roja";
String tamilSerialTwentyTwo = "Vanathai Pola";
String tamilSerialTwentyThree = "Thirumathi Hitler";
String tamilSerialTwentyFour = "Mullum Malarum";
String tamilSerialTwentyFive = "Arundhathi";
String tamilSerialTwentySix = "Anbe Sivam";
String tamilSerialTwentySeven = "Abiyum Naanum";
String tamilSerialTwentyEight = "Kalyana Parisu";
String tamilSerialTwentyNine = "Chithi 2";
String tamilSerialThirty = "Lakshmi Stores";

String malayalamSerialOne = "Chembarathi";
String malayalamSerialTwo = "Neeyum Njanum";
String malayalamSerialThree = "Kaiyethum Doorath";
String malayalamSerialFour = "Mrs Hitler";
String malayalamSerialFive = "Pookalam Varavayi";
String malayalamSerialSix = "Kabani";
String malayalamSerialSeven = "Sathya Enna Penkutty";
String malayalamSerialEight = "Vanambadi";
String malayalamSerialNine = "Seetha";
String malayalamSerialTen = "Ammuvinte Amma";
String malayalamSerialEleven = "Sumangali Bhava";
String malayalamSerialTwelve = "Ayalathe Sundari";
String malayalamSerialThirteen = "Manam Pole Mangalyam";
String malayalamSerialFourteen = "Pranayini";
String malayalamSerialFifteen = "Bharya";
String malayalamSerialSixteen = "Ente Mathavu";
String malayalamSerialSeventeen = "Krishnathulasi";
String malayalamSerialEighteen = "Indulekha";
String malayalamSerialNineteen = "Moonnumani";
String malayalamSerialTwenty = "Parasparam";
String malayalamSerialTwentyOne = "Sthreepadham";
String malayalamSerialTwentyTwo = "Swathi Nakshatram Chothi";
String malayalamSerialTwentyThree = "Sundari";
String malayalamSerialTwentyFour = "Ottachilambu";
String malayalamSerialTwentyFive = "Nokkethadhoorathu";
String malayalamSerialTwentySix = "Ponnambili";
String malayalamSerialTwentySeven = "Amma";
String malayalamSerialTwentyEight = "Devi Mahathmyam";
String malayalamSerialTwentyNine = "Unnimaya";
String malayalamSerialThirty = "Kudumbavilakku";

String hindiSerialOne = "Kumkum Bhagya";
String hindiSerialTwo = "Kundali Bhagya";
String hindiSerialThree = "Bhagya Lakshmi";
String hindiSerialFour = "Meet";
String hindiSerialFive = "Pyar Ka Pehla Naam Radha Mohan";
String hindiSerialSix = "Tujhse Hai Raabta";
String hindiSerialSeven = "Jamai Raja";
String hindiSerialEight = "Qubool Hai";
String hindiSerialNine = "Jodha Akbar";
String hindiSerialTen = "Pavitra Rishta";
String hindiSerialEleven = "Kasamh Se";
String hindiSerialTwelve = "Yeh Teri Galiyan";
String hindiSerialThirteen = "Aap Ke Aa Jane Se";
String hindiSerialFourteen = "Brahmarakshas";
String hindiSerialFifteen = "Ek Tha Raja Ek Thi Rani";
String hindiSerialSixteen = "Guddan Tumse Na Ho Payega";
String hindiSerialSeventeen = "Ishq Subhan Allah";
String hindiSerialEighteen = "Zindagi Ki Mehek";
String hindiSerialNineteen = "Kaleerein";
String hindiSerialTwenty = "Saat Phere";
String hindiSerialTwentyOne = "Punar Vivah";
String hindiSerialTwentyTwo = "Hitler Didi";
String hindiSerialTwentyThree = "Rab Se Hai Dua";
String hindiSerialTwentyFour = "Dil Dhoondta Hai";
String hindiSerialTwentyFive = "Jhansi Ki Rani";
String hindiSerialTwentySix = "Service Wali Bahu";
String hindiSerialTwentySeven = "Yeh Vaada Raha";
String hindiSerialTwentyEight = "Banoo Main Teri Dulhann";
String hindiSerialTwentyNine = "Kasam Tere Pyaar Ki";
String hindiSerialThirty = "Naagin";

String kannadaSerials[] = {
    kannadaSerialOne, kannadaSerialTwo, kannadaSerialThree, kannadaSerialFour, kannadaSerialFive,
    kannadaSerialSix, kannadaSerialSeven, kannadaSerialEight, kannadaSerialNine, kannadaSerialTen,
    kannadaSerialEleven, kannadaSerialTwelve, kannadaSerialThirteen, kannadaSerialFourteen, kannadaSerialFifteen,
    kannadaSerialSixteen, kannadaSerialSeventeen, kannadaSerialEighteen, kannadaSerialNineteen, kannadaSerialTwenty,
    kannadaSerialTwentyOne, kannadaSerialTwentyTwo, kannadaSerialTwentyThree, kannadaSerialTwentyFour, kannadaSerialTwentyFive,
    kannadaSerialTwentySix, kannadaSerialTwentySeven, kannadaSerialTwentyEight, kannadaSerialTwentyNine, kannadaSerialThirty
};
    for(String kannadaSerial : kannadaSerials)
		System.out.println( kannadaSerial);


String englishSerials[] = {
    englishSerialOne, englishSerialTwo, englishSerialThree, englishSerialFour, englishSerialFive,
    englishSerialSix, englishSerialSeven, englishSerialEight, englishSerialNine, englishSerialTen,
    englishSerialEleven, englishSerialTwelve, englishSerialThirteen, englishSerialFourteen, englishSerialFifteen,
    englishSerialSixteen, englishSerialSeventeen, englishSerialEighteen, englishSerialNineteen, englishSerialTwenty,
    englishSerialTwentyOne, englishSerialTwentyTwo, englishSerialTwentyThree, englishSerialTwentyFour, englishSerialTwentyFive,
    englishSerialTwentySix, englishSerialTwentySeven, englishSerialTwentyEight, englishSerialTwentyNine, englishSerialThirty
};
      for(String englishSerial : englishSerials)
		System.out.println( englishSerial);


String teluguSerials[] = {
    teluguSerialOne, teluguSerialTwo, teluguSerialThree, teluguSerialFour, teluguSerialFive,
    teluguSerialSix, teluguSerialSeven, teluguSerialEight, teluguSerialNine, teluguSerialTen,
    teluguSerialEleven, teluguSerialTwelve, teluguSerialThirteen, teluguSerialFourteen, teluguSerialFifteen,
    teluguSerialSixteen, teluguSerialSeventeen, teluguSerialEighteen, teluguSerialNineteen, teluguSerialTwenty,
    teluguSerialTwentyOne, teluguSerialTwentyTwo, teluguSerialTwentyThree, teluguSerialTwentyFour, teluguSerialTwentyFive,
    teluguSerialTwentySix, teluguSerialTwentySeven, teluguSerialTwentyEight, teluguSerialTwentyNine, teluguSerialThirty
};

for(String teluguSerial : teluguSerials)
		System.out.println( teluguSerial);


String tamilSerials[] = {
    tamilSerialOne, tamilSerialTwo, tamilSerialThree, tamilSerialFour, tamilSerialFive,
    tamilSerialSix, tamilSerialSeven, tamilSerialEight, tamilSerialNine, tamilSerialTen,
    tamilSerialEleven, tamilSerialTwelve, tamilSerialThirteen, tamilSerialFourteen, tamilSerialFifteen,
    tamilSerialSixteen, tamilSerialSeventeen, tamilSerialEighteen, tamilSerialNineteen, tamilSerialTwenty,
    tamilSerialTwentyOne, tamilSerialTwentyTwo, tamilSerialTwentyThree, tamilSerialTwentyFour, tamilSerialTwentyFive,
    tamilSerialTwentySix, tamilSerialTwentySeven, tamilSerialTwentyEight, tamilSerialTwentyNine, tamilSerialThirty
};
 for(String tamilSerial : tamilSerials)
		System.out.println( tamilSerial);

String malayalamSerials[] = {
    malayalamSerialOne, malayalamSerialTwo, malayalamSerialThree, malayalamSerialFour, malayalamSerialFive,
    malayalamSerialSix, malayalamSerialSeven, malayalamSerialEight, malayalamSerialNine, malayalamSerialTen,
    malayalamSerialEleven, malayalamSerialTwelve, malayalamSerialThirteen, malayalamSerialFourteen, malayalamSerialFifteen,
    malayalamSerialSixteen, malayalamSerialSeventeen, malayalamSerialEighteen, malayalamSerialNineteen, malayalamSerialTwenty,
    malayalamSerialTwentyOne, malayalamSerialTwentyTwo, malayalamSerialTwentyThree, malayalamSerialTwentyFour, malayalamSerialTwentyFive,
    malayalamSerialTwentySix, malayalamSerialTwentySeven, malayalamSerialTwentyEight, malayalamSerialTwentyNine, malayalamSerialThirty
};
   for(String malayalamSerial : malayalamSerials)
		System.out.println( malayalamSerial);


String hindiSerials[] = {
    hindiSerialOne, hindiSerialTwo, hindiSerialThree, hindiSerialFour, hindiSerialFive,
    hindiSerialSix, hindiSerialSeven, hindiSerialEight, hindiSerialNine, hindiSerialTen,
    hindiSerialEleven, hindiSerialTwelve, hindiSerialThirteen, hindiSerialFourteen, hindiSerialFifteen,
    hindiSerialSixteen, hindiSerialSeventeen, hindiSerialEighteen, hindiSerialNineteen, hindiSerialTwenty,
    hindiSerialTwentyOne, hindiSerialTwentyTwo, hindiSerialTwentyThree, hindiSerialTwentyFour, hindiSerialTwentyFive,
    hindiSerialTwentySix, hindiSerialTwentySeven, hindiSerialTwentyEight, hindiSerialTwentyNine, hindiSerialThirty
};

   for(String hindiSerial : hindiSerials)
		System.out.println( hindiSerial);*/



    }
	
	
	static void getKannadaSerial(){
		for(String kannSerial: kannadaSerials){
			System.out.println(kannSerial);
		}
	}
	
	static void getEnglishSerial(){
		for(String engSerial:englishSerials){
			System.out.println(engSerial);
		}
	}
	
	static void getTamilSerial(){
		for(String tamSerial:tamilSerials){
			System.out.println(tamSerial);
		}
	}
	 
	static void getTeluguSerial(){
        for(String teluSerial: teluguSerials){
            System.out.println(teluSerial);
        }
    }
     
    static void getHindiSerial(){
         for(String hinSerial:hindiSerials){
            System.out.println(hinSerial);
		 }
    }
}	
