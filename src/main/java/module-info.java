// ══════════════════════════════════════════════════════════════════
// module-info.java — SYSTÈME DE MODULES JAVA 9+
//
// Depuis Java 9, chaque projet peut déclarer un module
// qui contrôle ce qu'il exporte et ce dont il a besoin
// → Obligatoire pour JavaFX avec Maven
// ══════════════════════════════════════════════════════════════════

module com.analyzer {

    // On a besoin du module javafx.controls (TableView, Button, etc.)
    requires javafx.controls;

    // On a besoin de javafx.fxml (même si on ne l'utilise pas directement,
    // certains composants internes en dépendent)
    requires javafx.fxml;

    // On expose notre package à JavaFX pour le binding (PropertyValueFactory)
    // → Permet à javafx.base de lire les getters de FrequencyResult par réflexion
    opens com.analyzer to javafx.fxml, javafx.base;

    // On exporte notre package pour qu'il soit accessible
    exports com.analyzer;
}
