package com.analyzer;

// ══════════════════════════════════════════════════════════════════
// TextAnalyse.java  —  INTERFACE
//
// Tes classes (FrequencyAnalyzer, BasiqueAnal, ReadabilityAnalyzer)
// font déjà "implements TextAnalyse" → cette interface DOIT exister
// pour que le projet compile.
//
// NOTION : Interface
//   → Définit un CONTRAT : toute classe qui implémente TextAnalyse
//     est OBLIGÉE d'écrire sa propre méthode analyze()
//   → Permet de traiter tous tes analyzers de façon uniforme
// ══════════════════════════════════════════════════════════════════

public interface TextAnalyse {

    // Méthode que TOUTES tes classes doivent implémenter
    // Chacune la remplit différemment (@Override dans tes fichiers)
    void analyze(String text);

}
