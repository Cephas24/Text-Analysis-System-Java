package com.analyzer;

// ══════════════════════════════════════════════════════════════════
// SimilarityResult.java  —  RÉSULTAT DE COMPARAISON + CLONEABLE
//
// Ton SimilarityAnalyzer.compare() affiche tout via System.out.println
// → Pour l'UI JavaFX on a besoin d'un objet qui RETOURNE les résultats
// → On crée compare() en version "retourne un SimilarityResult"
// → Ton code original dans Analyzer.compareTexts() reste intact
//
// NOTION : Cloneable (deuxième exemple)
//   → Même principe que FrequencyResult : on peut copier ce résultat
//
// NOTION : Inner class non-statique (PlagiarismDetail)
//   → Classe définie à l'intérieur → accède aux champs de SimilarityResult
//   → Non-statique = elle est LIÉE à une instance de SimilarityResult
//   → Représente les détails supplémentaires sur le plagiat
// ══════════════════════════════════════════════════════════════════

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SimilarityResult implements Cloneable {

    // Le pourcentage de similarité entre les deux textes (ex: 73.5)
    private final double similarityPercent;

    // Vrai si similarité > 70% (plagiat possible)
    private final boolean plagiarism;

    // Nombre de mots en commun entre les deux textes
    private final int commonWords;

    // ── Constructeur ─────────────────────────────────────────────
    // Reçoit les données calculées par compareTexts()
    public SimilarityResult(double similarityPercent, boolean plagiarism, int commonWords) {
        this.similarityPercent = similarityPercent;
        this.plagiarism        = plagiarism;
        this.commonWords       = commonWords;
    }

    // ── Méthode statique de calcul ────────────────────────────────
    // Reprend EXACTEMENT la logique de ton SimilarityAnalyzer.compare()
    // mais RETOURNE un objet au lieu de faire System.out.println
    // → Appelée par l'UI pour afficher les résultats dans des Labels
    public static SimilarityResult compute(String text1, String text2) {

        // Même nettoyage que dans ton SimilarityAnalyzer
        String cleaned1 = text1.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", " ");
        String cleaned2 = text2.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", " ");
        String[] mots1  = cleaned1.split("\\s+");
        String[] mots2  = cleaned2.split("\\s+");

        // Mêmes Set que dans ton code
        // HashSet ici sert à éliminer les doublons,représenter un ensemble de mots uniques,
        // et aussi faciles permettre union/intersection
        Set<String> set1  = new HashSet<>(Arrays.asList(mots1));
        Set<String> set2  = new HashSet<>(Arrays.asList(mots2));

        Set<String> inter = new HashSet<>(set1);
        inter.retainAll(set2); // intersection = mots présents dans les deux

        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);    // union = tous les mots des deux textes

        // Même calcul que ton code
        double similarity = (double) inter.size() / union.size();

        // Retourne l'objet au lieu de System.out.println
        return new SimilarityResult(
                similarity * 100,  // pourcentage
                similarity > 0.7,  // plagiat si > 70%  (même seuil que ton code)
                inter.size()       // nombre de mots communs
        );
    }

    // ── Getters ──────────────────────────────────────────────────
    public double  getSimilarityPercent() { return similarityPercent; }
    public boolean isPlagiarism()         { return plagiarism; }
    public int     getCommonWords()       { return commonWords; }

    // ── CLONEABLE ────────────────────────────────────────────────
    @Override
    public SimilarityResult clone() {
        try {
            return (SimilarityResult) super.clone(); // copie bit à bit via Object
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone impossible", e);
        }
    }

    // ══════════════════════════════════════════════════════════════
    // INNER CLASS non-statique : PlagiarismDetail
    //
    // NOTION : Inner class
    //   → Définie à l'intérieur de SimilarityResult
    //   → Non-statique : elle peut accéder aux champs de l'instance
    //     parente (similarityPercent, plagiarism) DIRECTEMENT
    //   → Représente un rapport détaillé du résultat
    //   → Utilisée dans MainUI pour construire le message d'affichage
    // ══════════════════════════════════════════════════════════════
    public class PlagiarismDetail {

        // Construit un message de rapport lisible pour l'utilisateur
        // Accède directement à similarityPercent et plagiarism
        // car elle est une inner class de SimilarityResult
        public String buildReport() {
            // String.format() formate les valeurs dans le message
            String verdict = plagiarism              // accès direct au champ du parent
                    ? "⚠ Plagiat possible détecté !"
                    : "✓ Pas de plagiat détecté";

            return String.format(
                    "Similarité : %.1f%%\nMots communs : %d\n%s",
                    similarityPercent,   // accès direct au champ parent
                    commonWords,
                    verdict
            );
        }
    }
}
