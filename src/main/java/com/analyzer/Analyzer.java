package com.analyzer;
import java.util.*;

public class Analyzer {

   
    private final FrequencyAnalyzer frequencyAnalyzer;
    private final SimilarityAnalyzer similarityAnalyzer;
    private final ReadabilityAnalyzer readabilityAnalyzer ;
    private final BasiqueAnal basiqueAnal ;
    public Analyzer() {
        this.frequencyAnalyzer= new FrequencyAnalyzer();
        this.similarityAnalyzer= new SimilarityAnalyzer();
        this.readabilityAnalyzer = new ReadabilityAnalyzer();
        this.basiqueAnal = new BasiqueAnal();
    }

    // Analyse complète d’un texte
    public void analyzeText(String text) {
        System.out.println("=== TEXT ANALYSIS START ===");

        
        frequencyAnalyzer.analyze(text);
        readabilityAnalyzer.analyze(text);
        basiqueAnal.analyze(text);


        System.out.println("=== TEXT ANALYSIS END ===");
    }

    //Rechercher la frequ d'un mot
    public void RecherFreq(String mot){
        String mo=mot.toLowerCase();
        if(frequencyAnalyzer.getFrequency(mo)==0){
            System.out.println(mot+" n'esxiste pas dans le texte");
        }else{
            System.out.println("La frequence de "+mot+" est:"+frequencyAnalyzer.getFrequency(mo));
        }
    }
            //recherche par prefix
    public void RecherPref(String mot){
            String mo=mot.toLowerCase();
        if(frequencyAnalyzer.wordsWithPrefix(mo)==null){
            System.out.println("Aucun mots ne commence par "+mot+" dans le texte");
        }else{
            System.out.println(frequencyAnalyzer.wordsWithPrefix(mo));
        }
    }


        //recherche par suffix
    public void RecherSuf(String mot){
            String mo=mot.toLowerCase();
        if(frequencyAnalyzer.wordsWithPrefix(mo)==null){
            System.out.println("Aucun mots ne se termine par "+mot+" dans le texte");
        }else{
            System.out.println(frequencyAnalyzer.wordsWithSuffix(mo));
        }
    }



    // Analyse de comparaison (plagiat)
    public void compareTexts(String text1, String text2) {
        similarityAnalyzer.compare(text1, text2);
    }

    
    public FrequencyAnalyzer getFrequencyAnalyzer() {
        return frequencyAnalyzer;
    }

}