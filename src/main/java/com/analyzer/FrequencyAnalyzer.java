package com.analyzer;
import java.util.stream.Collectors;
import java.util.*;

public class FrequencyAnalyzer implements TextAnalyse{

    private Map<String, Integer> frequency=new HashMap<>();

    @Override
    public void analyze(String text){
        //je vais rendre tout le texte en minus puis remplacer tous ce que n'est pas lettre
        // ni chiffre ni espace par espace 
        String cleaned = text.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", " ");//Java, is powerful.Java!!!=Java  is powerful Java   
        //puis je découpe le texte chaîne en tableaude mot par espace ou esp mul(+),,retr a la lign et autres
        String[] mots = cleaned.split("\\s+");

        frequency.clear();

       for(String mo : mots){
            if(frequency.containsKey(mo)){
            frequency.put(mo, frequency.get(mo) + 1);
            }
            else{
            frequency.put(mo,1);
        }
        
}
}


    //pour l'ui
     public List<FrequencyResult> getResults() {

        return frequency.entrySet()
                .stream()
                .map(e -> new FrequencyResult(e.getKey(), e.getValue()))//Transformation en objets (FrequencyResult)
                .sorted((a, b) -> b.getFrequency() - a.getFrequency())
                .collect(Collectors.toList());//transformer en list pour pouvoir utiliser javafx
    }

    


    public int getFrequency(String word){
        if(frequency.containsKey(word)){
           return frequency.get(word);
        }else{
            return 0;
        }
    }

    public List<String> wordsWithPrefix(String prefix) {

    List<String> result = new ArrayList<>();

    for (String word : frequency.keySet()) {

        if (word.startsWith(prefix.toLowerCase())) {
            result.add(word);
        }
    }

    return result;
    }


    public List<String> wordsWithSuffix(String suffix) {

    List<String> result = new ArrayList<>();

    for (String word : frequency.keySet()) {

        if (word.endsWith(suffix.toLowerCase())) {
            result.add(word);
        }
    }

    return result;
}




    public String longestWord() {
    return frequency.keySet()// recup les key(mot)
            .stream() //transforme en stream
            .max(Comparator.comparing(String::length))//comparer les mots et leur taille
            .orElse(null);

 }


    public String mostFrequentWord() {
        return frequency.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())//le resultat n'est un string c'est une map
                .map(Map.Entry::getKey)// c'est pour cela on utilise sa pr extraire la key(Mot)
                .orElse(null);
    }

    public String leastFrequentWord() {
        return frequency.entrySet()
                .stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }
}