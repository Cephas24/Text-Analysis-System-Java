package com.analyzer;

// ══════════════════════════════════════════════════════════════════
// UIHelper.java  —  VARARGS + METHOD REFERENCE
//
// Classe utilitaire pour l'interface JavaFX
// Regroupe des méthodes réutilisables dans MainUI
//
// NOTION : Varargs (Variable Arguments)
//   → "String..." ou "Node..." = nombre variable d'arguments
//   → On peut appeler la méthode avec 1, 2, 3... ou N arguments
//   → Java regroupe automatiquement les arguments dans un tableau
//   → Exemple : buildMessage("Mots:", "42", "Phrases:", "5")
//               → args = ["Mots:", "42", "Phrases:", "5"]
//
// NOTION : Method reference  (::)
//   → Raccourci pour une lambda qui appelle UNE seule méthode
//   → String::toUpperCase  équivaut à  s -> s.toUpperCase()
//   → Rend le code plus lisible quand la lambda est simple
// ══════════════════════════════════════════════════════════════════

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UIHelper {

    // ── VARARGS : buildMessage() ──────────────────────────────────
    // NOTION : Varargs
    //   → "String... parts" = on peut passer autant de String qu'on veut
    //   → Appelée avec : buildMessage("Mots :", "12", "Phrases :", "3")
    //   → Java crée un tableau parts[] = ["Mots :", "12", "Phrases :", "3"]
    //   → On joint tout avec des sauts de ligne pour afficher dans un Label
    public static String buildMessage(String... parts) {
        // Arrays.stream(parts) → stream sur le tableau varargs
        // Collectors.joining("\n") → joint chaque élément avec un saut de ligne
        return Arrays.stream(parts)
                .collect(Collectors.joining("\n")); // joint : "Mots :\n12\nPhrases :\n3"
    }

    // ── METHOD REFERENCE : toUpperCaseAll() ──────────────────────
    // NOTION : Method reference
    //   → String::toUpperCase est une METHOD REFERENCE
    //   → Équivaut exactement à écrire :  s -> s.toUpperCase()
    //   → On l'utilise quand la lambda ne fait qu'appeler une méthode
    //   → Plus lisible et concis
    //
    // Reçoit une liste de mots et retourne les mêmes en MAJUSCULES
    public static List<String> toUpperCaseAll(List<String> words) {
        return words.stream()
                .map(String::toUpperCase) // METHOD REFERENCE : pour chaque mot → .toUpperCase()
                .collect(Collectors.toList());
    }

    // ── VARARGS : addLabels() ─────────────────────────────────────
    // NOTION : Varargs (deuxième exemple)
    //   → "Label... labels" → nombre variable de Labels JavaFX
    //   → Permet d'ajouter plusieurs Labels à un VBox en un seul appel
    //   → Appelée dans MainUI : addLabels(box, label1, label2, label3)
    public static void addLabels(VBox container, Label... labels) {
        // Arrays.asList() → convertit le tableau varargs en List
        // container.getChildren() → la liste des enfants du VBox
        // addAll() → ajoute tous les Labels d'un coup
        container.getChildren().addAll(Arrays.asList(labels));
    }

    // ── METHOD REFERENCE + VARARGS : filterNonEmpty() ────────────
    // NOTION combinée :
    //   → Varargs : "String... values" → N'importe combien de Strings
    //   → Method reference : String::isEmpty → vérifie si le string est vide
    //   → !s.isEmpty() → on garde les NON-vides (filter inverse)
    //
    // Filtre et retourne seulement les Strings non vides
    public static List<String> filterNonEmpty(String... values) {
        return Arrays.stream(values)           // stream sur le tableau varargs
                .filter(s -> !s.isEmpty())     // garde les non-vides
                .collect(Collectors.toList()); // retourne en List
    }
}
