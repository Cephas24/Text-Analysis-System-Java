package com.analyzer;

// ══════════════════════════════════════════════════════════════════
// AnalysisFilter.java  —  GENERICS + PREDEFINED FUNCTIONAL INTERFACES
//
// NOTION : Generics <T>
//   → <T> = paramètre de type : la classe fonctionne avec N'IMPORTE
//     quel type (FrequencyResult, String, etc.)
//   → Évite de réécrire une classe de filtre pour chaque type
//   → Exemple : AnalysisFilter<FrequencyResult> filtre des résultats
//               AnalysisFilter<String>          filtre des mots
//
// NOTION : Predefined functional interfaces
//   → Java fournit des interfaces fonctionnelles prêtes à l'emploi
//     dans java.util.function :
//       • Predicate<T>  → teste une condition  → retourne boolean
//       • Function<T,R> → transforme T en R    → retourne R
//       • Consumer<T>   → consomme T           → retourne void
//   → Utilisées ici avec des lambdas pour filtrer / transformer
// ══════════════════════════════════════════════════════════════════

import java.util.List;
import java.util.function.Consumer;   // Predefined functional interface
import java.util.function.Function;   // Predefined functional interface
import java.util.function.Predicate;  // Predefined functional interface
import java.util.stream.Collectors;

// <T> = Generics : cette classe s'adapte à tout type de donnée
public class AnalysisFilter<T> {

    // La liste de données sur laquelle on va appliquer les filtres
    // Generics : List<T> = liste de n'importe quel type
    private final List<T> data;

    // Constructeur : reçoit la liste à filtrer
    public AnalysisFilter(List<T> data) {
        this.data = data; // on stocke la liste
    }

    // ── PREDICATE : filter() ─────────────────────────────────────
    // NOTION : Predefined functional interface → Predicate<T>
    //   → Predicate<T> est une interface de java.util.function
    //   → Elle a une seule méthode : boolean test(T t)
    //   → On la passe en paramètre → on peut définir N'IMPORTE quelle
    //     condition à l'appel (avec une lambda)
    //
    // Exemple d'appel dans MainUI :
    //   filter.filter(r -> r.getFrequency() > 2)
    //   → retourne seulement les mots qui apparaissent plus de 2 fois
    public List<T> filter(Predicate<T> condition) {
        return data.stream()               // transforme la liste en Stream
                .filter(condition)         // garde seulement ceux qui passent le test
                .collect(Collectors.toList()); // retransforme en List
    }

    // ── FUNCTION : transform() ───────────────────────────────────
    // NOTION : Predefined functional interface → Function<T,R>
    //   → Function<T,R> transforme chaque élément de type T en type R
    //   → Ici T=FrequencyResult, R=String (on extrait juste le mot)
    //
    // Exemple d'appel :
    //   filter.transform(r -> r.getWord().toUpperCase())
    //   → retourne une List<String> avec tous les mots en majuscules
    public <R> List<R> transform(Function<T, R> transformer) {
        return data.stream()
                .map(transformer)              // applique la transformation sur chaque élément
                .collect(Collectors.toList()); // collecte en List<R>
    }

    // ── CONSUMER : forEach() ─────────────────────────────────────
    // NOTION : Predefined functional interface → Consumer<T>
    //   → Consumer<T> consomme chaque élément sans rien retourner (void)
    //   → Utile pour exécuter une action sur chaque élément
    //
    // Exemple d'appel :
    //   filter.applyToEach(r -> System.out.println(r.getWord()))
    public void applyToEach(Consumer<T> action) {
        data.stream()
                .forEach(action); // Stream API + Consumer : applique l'action sur chaque élément
    }
}
