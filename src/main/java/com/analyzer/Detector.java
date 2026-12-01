package com.analyzer;
public class Detector{


public void detectUrl(String text){
	String[] mots=text.split("\\s+");

	for(String mo:mots){
		if(mo.startsWith("https://") || mo.startsWith("http://") || mo.startsWith("www.") ){
			System.out.println("Url trouvée: "+mo);
		}
	}
}


public void detectPhones(String text) {

    String[] mots = text.split("\\s+");

    for (String mot : mots) {

        int digits = 0;

        for (char c : mot.toCharArray()) {

            if (Character.isDigit(c)) {
                digits++;
            }
        }

        
        if (digits >= 8 && digits <= 15) {
            System.out.println("Phone trouvé : " + mot);
        }
    }
}


	public void detectEmails(String text){

    String[] mots=text.split("\\s+");

    for (String mot : mots) {

        if (mot.contains("@") && mot.contains(".")) {

                System.out.println("Email trouvé : " + mot);
            
        }
    }
	}


}