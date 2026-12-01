package com.analyzer;
import java.util.*;

public class SimilarityAnalyzer{

    public void compare(String text1, String text2){

          // HashSet ici sert à éliminer les doublons,représenter un ensemble de mots uniques,
        // et aussi faciles permettre union/intersection

        String cleaned1 = text1.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", " ");
        String cleaned2 = text2.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", " ");
        String[] mots1 = cleaned1.split("\\s+");
        String[] mots2 = cleaned2.split("\\s+");

        Set<String> set1 = new HashSet<>(Arrays.asList(mots1));
        Set<String> set2 = new HashSet<>(Arrays.asList(mots2));

        Set<String> inter=new HashSet<>(set1);
        inter.retainAll(set2);

        Set<String> union=new HashSet<>(set1);
        union.addAll(set2);

        double similarity = (double) inter.size() / union.size();

        System.out.println("Similarity: " + (similarity * 100) + "%");

        if (similarity > 0.7) {
            System.out.println("Possible plagiarism detected");
        }else{
            System.out.println("Not Possible plagiarism detected");
        }
    }
}