package com.analyzer;

// ══════════════════════════════════════════════════════════════════
// MainApp.java  —  POINT D'ENTRÉE JAVAFX
//
// JavaFX exige que la classe principale hérite de Application
// et implémente la méthode start() qui reçoit la fenêtre (Stage)
// ══════════════════════════════════════════════════════════════════

import javafx.application.Application; // classe de base pour toute app JavaFX
import javafx.stage.Stage;             // Stage = la fenêtre principale (comme un théâtre)

public class MainApp extends Application {

    // start() est appelée automatiquement par JavaFX après launch()
    // Stage primaryStage = la fenêtre principale que JavaFX nous donne
    @Override
    public void start(Stage primaryStage) {

        // On crée notre interface principale en lui passant la fenêtre
        // MainUI s'occupe de tout : titre, taille, onglets, composants
        new MainUI(primaryStage);

        // Affiche la fenêtre (sans ça, rien n'apparaît à l'écran)
        primaryStage.show();
    }

    // main() = point d'entrée Java classique
    // launch(args) démarre le thread JavaFX et appelle start()
    public static void main(String[] args) {
        launch(args); // démarre l'application JavaFX
    }
}
