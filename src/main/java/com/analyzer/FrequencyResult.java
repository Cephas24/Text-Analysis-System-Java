package com.analyzer;

// ══════════════════════════════════════════════════════════════════
// FrequencyResult.java  —  MODÈLE DE DONNÉES + CLONEABLE
//
// Ton FrequencyAnalyzer.getResults() crée déjà des objets
// FrequencyResult :  new FrequencyResult(e.getKey(), e.getValue())
// → cette classe DOIT exister pour compiler
//
// NOTION : Cloneable
//   → Interface marqueur (sans méthode) qui autorise la copie d'objet
//   → On surcharge clone() pour créer une copie indépendante
//   → Utile si on veut sauvegarder les résultats sans modifier l'original
//
// NOTION : Inner class (statique)
//   → WordStats est une classe définie À L'INTÉRIEUR de FrequencyResult
//   → Elle regroupe des statistiques supplémentaires liées au résultat
//   → "static" → elle n'a pas besoin d'une instance de FrequencyResult
// ══════════════════════════════════════════════════════════════════

public class FrequencyResult implements Cloneable {
    // Cloneable → on déclare que cette classe peut être clonée

    // Le mot analysé (ex: "java")
    private String word;

    // Le nombre de fois qu'il apparaît dans le texte
    private int frequency;

    // ── Constructeur ─────────────────────────────────────────────
    // Appelé dans ton FrequencyAnalyzer :
    //   new FrequencyResult(e.getKey(), e.getValue())
    //   e.getKey()   = le mot     | e.getValue() = son nombre d'occurrences
    public FrequencyResult(String word, int frequency) {
        this.word      = word;      // stocke le mot
        this.frequency = frequency; // stocke le nombre d'occurrences
    }

    // ── Getters ──────────────────────────────────────────────────
    // JavaFX TableView utilise ces getters via PropertyValueFactory
    // PropertyValueFactory("word")      → cherche getWord()
    // PropertyValueFactory("frequency") → cherche getFrequency()

    public String getWord()      { return word; }
    public int    getFrequency() { return frequency; }

    // ── CLONEABLE : clone() ──────────────────────────────────────
    // Crée une copie exacte et indépendante de cet objet
    // Pourquoi ? → Pour sauvegarder un résultat sans risquer de le modifier
    @Override
    public FrequencyResult clone() {
        try {
            // super.clone() = copie bit à bit fournie par Object
            return (FrequencyResult) super.clone();
            // On caste en FrequencyResult car clone() retourne Object
        } catch (CloneNotSupportedException e) {
            // Ne peut pas arriver car on implémente Cloneable
            // mais Java oblige à gérer cette exception checked
            throw new RuntimeException("Clone impossible", e);
        }
    }

    // ══════════════════════════════════════════════════════════════
    // INNER CLASS STATIQUE : WordStats
    //
    // NOTION : Inner class
    //   → Classe définie à l'intérieur d'une autre classe
    //   → "static" = elle n'a pas besoin d'une instance de FrequencyResult
    //   → Elle regroupe des infos complémentaires sur les stats globales
    //   → Utilisée dans MainUI pour afficher mot le + fréquent / le plus long
    // ══════════════════════════════════════════════════════════════
    public static class WordStats {

        // Le mot le plus fréquent du texte analysé
        private final String mostFrequent;

        // Le mot le plus long du texte analysé
        private final String longest;

        // Le mot le moins fréquent du texte analysé
        private final String leastFrequent;

        // Constructeur : reçoit les 3 stats d'un coup
        public WordStats(String mostFrequent, String longest, String leastFrequent) {
            this.mostFrequent  = mostFrequent;
            this.longest       = longest;
            this.leastFrequent = leastFrequent;
        }

        // Getters pour l'affichage dans l'UI
        public String getMostFrequent()  { return mostFrequent; }
        public String getLongest()       { return longest; }
        public String getLeastFrequent() { return leastFrequent; }
    }
}
