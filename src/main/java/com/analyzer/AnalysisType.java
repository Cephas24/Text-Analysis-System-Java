package com.analyzer;

// ══════════════════════════════════════════════════════════════════
// AnalysisType.java  —  ENUM
//
// NOTION : Enum
//   → Un Enum est un type spécial qui représente un ensemble fixe
//     de constantes nommées (comme une liste de choix immuables)
//   → Ici il représente les 4 types d'analyse disponibles dans l'app
//   → Chaque constante porte un label lisible utilisé dans les onglets
//     de l'interface JavaFX (ex: le titre du Tab)
// ══════════════════════════════════════════════════════════════════

public enum AnalysisType {

    // Chaque valeur de l'enum a un label (le texte affiché dans l'UI)
    BASIQUE("Analyse Basique"),       // → onglet BasiqueAnal
    FREQUENCY("Fréquence des Mots"), // → onglet FrequencyAnalyzer + TableView
    SIMILARITY("Similarité"),        // → onglet SimilarityAnalyzer
    READABILITY("Lisibilité"),       // → onglet ReadabilityAnalyzer
    DETECTOR("Détecteur");           // → onglet Detector (URL/email/phone)

    // Champ privé : le texte du label stocké dans chaque constante
    private final String label;

    // Constructeur de l'enum : appelé automatiquement pour chaque constante
    // ex: BASIQUE appelle AnalysisType("Analyse Basique")
    AnalysisType(String label) {
        this.label = label; // on stocke le label dans le champ
    }

    // Getter : permet de récupérer le label depuis l'UI
    // ex: AnalysisType.FREQUENCY.getLabel() → "Fréquence des Mots"
    public String getLabel() {
        return label;
    }
}
