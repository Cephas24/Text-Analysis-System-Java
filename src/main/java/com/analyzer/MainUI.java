package com.analyzer;

// ══════════════════════════════════════════════════════════════════
// MainUI.java  —  INTERFACE GRAPHIQUE JAVAFX COMPLÈTE
//
// Notions utilisées ici :
//   • Lambda expression     → e -> { ... } pour les boutons/événements
//   • Method reference      → String::toUpperCase, System.out::println
//   • Anonymous class       → new EventHandler<>() { ... }
//   • Varargs               → UIHelper.buildMessage("a","b","c")
//   • Predefined functional → Predicate dans AnalysisFilter
//   • Stream API            → .stream().filter().collect()
//   • Map interface         → Map<String, Integer> dans FrequencyAnalyzer
//   • Enum                  → AnalysisType.BASIQUE.getLabel()
//   • Generics              → AnalysisFilter<FrequencyResult>
//   • Cloneable             → result.clone()
//   • Inner class           → SimilarityResult.PlagiarismDetail
// ══════════════════════════════════════════════════════════════════

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.List;
import java.util.function.Predicate;

public class MainUI {

    // ── Tes classes → utilisées telles quelles, sans modification ──
    private final Analyzer  analyzer  = new Analyzer();   // ton Analyzer.java
    private final Detector  detector  = new Detector();   // ton Detector.java

    // ── Composants JavaFX partagés entre onglets ────────────────
    private TextArea mainTextArea; // la zone de texte principale (onglet Basique)

    // ── Constructeur : construit toute la fenêtre ────────────────
    public MainUI(Stage stage) {

        // Titre de la fenêtre (barre en haut)
        stage.setTitle("Smart Text Analyzer");

        // TabPane = le composant JavaFX qui gère les onglets
        TabPane tabPane = new TabPane();

        // On crée un onglet pour chaque type d'analyse
        // AnalysisType.BASIQUE.getLabel() → utilise l'ENUM pour le titre
        tabPane.getTabs().addAll(
                buildBasiqueTab(),        // Onglet 1 : Analyse Basique
                buildFrequencyTab(),      // Onglet 2 : Fréquence
                buildSimilarityTab(),     // Onglet 3 : Similarité
                buildReadabilityTab(),    // Onglet 4 : Lisibilité
                buildDetectorTab()        // Onglet 5 : Détecteur
        );

        // Empêche la fermeture des onglets (pas de croix sur chaque Tab)
        tabPane.getTabs().forEach(tab -> tab.setClosable(false));
        // ↑ LAMBDA : tab -> tab.setClosable(false)
        //   Pour chaque onglet, on désactive le bouton de fermeture

        // Scene = le contenu de la fenêtre (largeur x hauteur)
        Scene scene = new Scene(tabPane, 850, 620);

        // Chargement du fichier CSS pour les couleurs/styles
        String css = getClass().getResource("/styles.css") != null
                ? getClass().getResource("/styles.css").toExternalForm()
                : null;
        if (css != null) scene.getStylesheets().add(css);

        // On attache la scène à la fenêtre (Stage)
        stage.setScene(scene);
        stage.setMinWidth(700);
        stage.setMinHeight(500);
    }

    // ══════════════════════════════════════════════════════════════
    // ONGLET 1 : ANALYSE BASIQUE  (BasiqueAnal.java)
    // Notions : Lambda, Anonymous class, Varargs, Enum
    // ══════════════════════════════════════════════════════════════
    private Tab buildBasiqueTab() {

        // ── ENUM : on utilise AnalysisType pour le titre de l'onglet ──
        Tab tab = new Tab(AnalysisType.BASIQUE.getLabel());
        // AnalysisType.BASIQUE → constante enum
        // .getLabel()          → méthode définie dans l'enum → "Analyse Basique"

        VBox root = new VBox(12); // VBox = colonne verticale, 12px entre éléments
        root.setPadding(new Insets(16)); // marges internes de 16px

        // Titre
        Label titre = new Label("Analyse Basique du Texte");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titre.setTextFill(Color.web("#2c3e50"));

        // Zone de texte principale (partagée avec d'autres onglets)
        mainTextArea = new TextArea();
        mainTextArea.setPromptText("Entrez votre texte ici...");
        mainTextArea.setPrefRowCount(8); // hauteur = 8 lignes
        mainTextArea.setWrapText(true);  // retour à la ligne automatique
        mainTextArea.getStyleClass().add("text-area-style");

        // Label qui affichera les résultats
        Label resultLabel = new Label("Les résultats apparaîtront ici.");
        resultLabel.setWrapText(true);
        resultLabel.getStyleClass().add("result-label");

        // Bouton Analyser
        Button btnAnalyser = new Button("Analyser");
        btnAnalyser.getStyleClass().add("btn-primary");

        // ── ANONYMOUS CLASS ─────────────────────────────────────────
        // NOTION : Anonymous class
        //   → Classe créée et utilisée EN UNE SEULE FOIS, sans nom
        //   → Implémente l'interface EventHandler<ActionEvent>
        //   → Équivaut à créer une classe séparée juste pour ce bouton
        //   → Utile quand on a besoin d'une logique spécifique une seule fois
        btnAnalyser.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                // Récupère le texte entré par l'utilisateur
                String text = mainTextArea.getText();

                // Vérifie que l'utilisateur a entré quelque chose
                if (text == null || text.trim().isEmpty()) {
                    resultLabel.setText("⚠ Veuillez entrer du texte.");
                    return; // sort de la méthode si vide
                }

                // Appelle ton BasiqueAnal via Analyzer (ton code intact)
                // basiqueAnal.analyze() est appelé à l'intérieur
                analyzer.analyzeText(text);

                // Calcule les stats manuellement pour les afficher dans l'UI
                String cleaned   = text.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", " ");
                String[] mots    = cleaned.split("\\s+");
                String[] phrases = text.split("[.!?]");

                // ── VARARGS : UIHelper.buildMessage() ──────────────
                // NOTION : Varargs
                //   → On passe autant de String qu'on veut
                //   → buildMessage("a","b","c","d") → joint avec \n
                String message = UIHelper.buildMessage(
                        "Nombre de mots    : " + mots.length,
                        "Nombre de phrases : " + phrases.length,
                        "Nombre de caractères : " + text.length()
                );

                // Affiche le résultat dans le Label
                resultLabel.setText(message);
            }
        });
        // Fin Anonymous class ────────────────────────────────────────

        // Bouton Effacer (ici on utilise une LAMBDA, plus court qu'une anonymous class)
        Button btnEffacer = new Button("Effacer");
        btnEffacer.getStyleClass().add("btn-secondary");

        // ── LAMBDA EXPRESSION ────────────────────────────────────────
        // NOTION : Lambda expression
        //   → e -> { ... } = version courte d'une anonymous class
        //   → "e" = l'événement ActionEvent (on n'en a pas besoin ici)
        //   → Équivaut à : new EventHandler<ActionEvent>() { public void handle(ActionEvent e){...} }
        //   → Possible car EventHandler est une interface fonctionnelle (1 seule méthode)
        btnEffacer.setOnAction(e -> {
            mainTextArea.clear();        // vide la zone de texte
            resultLabel.setText("Les résultats apparaîtront ici."); // reset le label
        });

        // Ligne de boutons côte à côte
        HBox btnBar = new HBox(10, btnAnalyser, btnEffacer);

        // ── UIHelper.addLabels() avec VARARGS ────────────────────────
        // addLabels() reçoit un VBox et N Labels (varargs)
        // IMPORTANT : varargs Label... n'accepte QUE des Labels
        // → on l'utilise pour les titres/labels, puis on ajoute
        //   les autres composants (TextArea, HBox) séparément
        VBox resultBox = new VBox(8);
        UIHelper.addLabels(resultBox, titre, new Label("Texte à analyser :"));
        // addLabels() : on passe 2 Labels d'un coup grâce aux varargs

        // Les composants non-Label s'ajoutent via getChildren().addAll()
        resultBox.getChildren().addAll(mainTextArea, btnBar, resultLabel);

        root.getChildren().add(resultBox);
        tab.setContent(new ScrollPane(root)); // ScrollPane = défilement si contenu trop grand
        return tab;
    }

    // ══════════════════════════════════════════════════════════════
    // ONGLET 2 : FRÉQUENCE DES MOTS  (FrequencyAnalyzer.java)
    // Notions : Lambda, Method reference, Generics, Predicate, Stream, Map
    // ══════════════════════════════════════════════════════════════
    private Tab buildFrequencyTab() {

        Tab tab = new Tab(AnalysisType.FREQUENCY.getLabel()); // ENUM → "Fréquence des Mots"

        VBox root = new VBox(12);
        root.setPadding(new Insets(16));

        Label titre = new Label("Analyse de Fréquence des Mots");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titre.setTextFill(Color.web("#2c3e50"));

        TextArea textArea = new TextArea();
        textArea.setPromptText("Entrez le texte à analyser...");
        textArea.setPrefRowCount(6);
        textArea.setWrapText(true);
        textArea.getStyleClass().add("text-area-style");

        // Champ pour filtrer les mots (ex: "ja" → affiche "java", "javascript")
        TextField filterField = new TextField();
        filterField.setPromptText("Filtrer : entrez un préfixe...");

        // Label pour les stats supplémentaires (mot le plus long, etc.)
        Label statsLabel = new Label("");
        statsLabel.setWrapText(true);
        statsLabel.getStyleClass().add("result-label");

        // ── TABLE VIEW ─────────────────────────────────────────────
        // TableView<FrequencyResult> = tableau qui affiche des FrequencyResult
        // Chaque ligne = un objet FrequencyResult
        // ObservableList = liste que JavaFX surveille pour mettre à jour l'UI
        TableView<FrequencyResult> table = new TableView<>();
        ObservableList<FrequencyResult> tableData = FXCollections.observableArrayList();
        table.setItems(tableData); // lie la liste au tableau

        // Colonne "Mot" → PropertyValueFactory("word") appelle getWord() sur chaque FrequencyResult
        TableColumn<FrequencyResult, String> colMot = new TableColumn<>("Mot");
        colMot.setCellValueFactory(new PropertyValueFactory<>("word"));
        // PropertyValueFactory("word") cherche automatiquement getWord()
        colMot.setPrefWidth(220);

        // Colonne "Fréquence" → appelle getFrequency()
        TableColumn<FrequencyResult, Integer> colFreq = new TableColumn<>("Fréquence");
        colFreq.setCellValueFactory(new PropertyValueFactory<>("frequency"));
        colFreq.setPrefWidth(120);

        // Ajoute les colonnes au tableau
        table.getColumns().addAll(colMot, colFreq);
        table.setPrefHeight(220);

        Button btnAnalyser = new Button("Analyser la fréquence");
        btnAnalyser.getStyleClass().add("btn-primary");

        // ── LAMBDA + GENERICS + PREDICATE + STREAM + MAP ─────────────
        btnAnalyser.setOnAction(e -> {
            // e -> { ... } = LAMBDA EXPRESSION (au lieu d'anonymous class)

            String text = textArea.getText();
            if (text == null || text.trim().isEmpty()) return;

            // Appelle ton FrequencyAnalyzer.analyze() (TON CODE)
            // analyze() remplit la Map<String, Integer> frequency
            analyzer.getFrequencyAnalyzer().analyze(text);

            // getResults() utilise ton Stream API + Map.entrySet()
            // et retourne List<FrequencyResult>
            List<FrequencyResult> results = analyzer.getFrequencyAnalyzer().getResults();

            // ── GENERICS + PREDEFINED FUNCTIONAL (Predicate) ─────────
            // NOTION : Generics
            //   → AnalysisFilter<FrequencyResult> = classe générique
            //     instanciée pour le type FrequencyResult
            // NOTION : Predicate (predefined functional interface)
            //   → Predicate<FrequencyResult> = condition qui retourne boolean
            //   → On la crée ici comme variable (réutilisable)
            AnalysisFilter<FrequencyResult> filter = new AnalysisFilter<>(results);
            // ↑ Generics : <FrequencyResult> spécifie le type de la liste

            // Predicate : on garde seulement les mots qui apparaissent > 1 fois
            Predicate<FrequencyResult> plusDeUne = r -> r.getFrequency() > 1;
            // r -> r.getFrequency() > 1 = LAMBDA qui implémente Predicate.test()

            // filter.filter() utilise le Predicate pour filtrer la liste
            List<FrequencyResult> filtered = filter.filter(plusDeUne);

            // ── STREAM API ──────────────────────────────────────────
            // Si l'utilisateur a entré un préfixe dans filterField
            String prefix = filterField.getText().trim().toLowerCase();
            if (!prefix.isEmpty()) {
                // Stream : filtre les résultats par préfixe
                // r -> r.getWord().startsWith(prefix) = LAMBDA
                filtered = filtered.stream()
                        .filter(r -> r.getWord().startsWith(prefix))
                        .collect(java.util.stream.Collectors.toList());
            }

            // Met à jour le tableau avec les résultats filtrés
            tableData.setAll(filtered);

            // ── INNER CLASS : FrequencyResult.WordStats ─────────────
            // Récupère les stats via ton FrequencyAnalyzer
            String mostFreq  = analyzer.getFrequencyAnalyzer().mostFrequentWord();
            String longest   = analyzer.getFrequencyAnalyzer().longestWord();
            String leastFreq = analyzer.getFrequencyAnalyzer().leastFrequentWord();

            // WordStats est l'INNER CLASS de FrequencyResult
            FrequencyResult.WordStats stats =
                    new FrequencyResult.WordStats(mostFreq, longest, leastFreq);
            // ↑ Accès via FrequencyResult.WordStats (inner class statique)

            // ── VARARGS : UIHelper.buildMessage() ───────────────────
            statsLabel.setText(UIHelper.buildMessage(
                    "Mot le + fréquent : " + stats.getMostFrequent(),
                    "Mot le + long     : " + stats.getLongest(),
                    "Mot le - fréquent : " + stats.getLeastFrequent(),
                    "Total mots distincts : " + results.size()
            ));

            // ── CLONEABLE ───────────────────────────────────────────
            // Démontre le clone : on copie le premier résultat
            if (!results.isEmpty()) {
                FrequencyResult original = results.get(0);
                FrequencyResult copie    = original.clone(); // clone() de Cloneable
                // copie est indépendante de original
                System.out.println("Clone : " + copie.getWord() + " = " + copie.getFrequency());
            }
        });

        // ── METHOD REFERENCE : Recherche par préfixe ─────────────────
        Button btnPrefixe = new Button("Chercher par préfixe");
        btnPrefixe.getStyleClass().add("btn-secondary");

        btnPrefixe.setOnAction(e -> {
            String prefix = filterField.getText().trim();
            if (prefix.isEmpty()) return;

            // Appelle ton RecherPref() de Analyzer (TON CODE intact)
            analyzer.RecherPref(prefix);

            // Récupère la liste et l'affiche dans le tableau
            List<String> motsAvecPrefixe =
                    analyzer.getFrequencyAnalyzer().wordsWithPrefix(prefix.toLowerCase());

            // ── METHOD REFERENCE ────────────────────────────────────
            // NOTION : Method reference
            //   → UIHelper.toUpperCaseAll() utilise String::toUpperCase
            //   → Ici on crée une List<FrequencyResult> depuis les mots trouvés
            //   → .stream()  → transforme en Stream<String>
            //   → .map(...)  → transforme chaque String en FrequencyResult
            List<FrequencyResult> resultsPrefixe = motsAvecPrefixe.stream()
                    .map(mot -> new FrequencyResult(   // LAMBDA : String → FrequencyResult
                            mot,
                            analyzer.getFrequencyAnalyzer().getFrequency(mot)
                    ))
                    .collect(java.util.stream.Collectors.toList());

            tableData.setAll(resultsPrefixe); // met à jour le tableau
        });

        HBox btnBar = new HBox(10, btnAnalyser, filterField, btnPrefixe);
        btnBar.setAlignment(Pos.CENTER_LEFT);

        root.getChildren().addAll(titre, new Label("Texte :"), textArea,
                btnBar, table, statsLabel);
        tab.setContent(new ScrollPane(root));
        return tab;
    }

    // ══════════════════════════════════════════════════════════════
    // ONGLET 3 : SIMILARITÉ  (SimilarityAnalyzer.java)
    // Notions : Lambda, Inner class, Cloneable
    // ══════════════════════════════════════════════════════════════
    private Tab buildSimilarityTab() {

        Tab tab = new Tab(AnalysisType.SIMILARITY.getLabel()); // ENUM

        VBox root = new VBox(12);
        root.setPadding(new Insets(16));

        Label titre = new Label("Comparaison de Similarité");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titre.setTextFill(Color.web("#2c3e50"));

        // Deux zones de texte côte à côte
        TextArea area1 = new TextArea();
        area1.setPromptText("Premier texte...");
        area1.setPrefRowCount(7);
        area1.setWrapText(true);
        area1.getStyleClass().add("text-area-style");

        TextArea area2 = new TextArea();
        area2.setPromptText("Deuxième texte...");
        area2.setPrefRowCount(7);
        area2.setWrapText(true);
        area2.getStyleClass().add("text-area-style");

        HBox textBoxes = new HBox(12, area1, area2); // les 2 zones côte à côte
        HBox.setHgrow(area1, Priority.ALWAYS); // chaque zone prend la moitié
        HBox.setHgrow(area2, Priority.ALWAYS);

        Label resultLabel = new Label("Résultats ici.");
        resultLabel.setWrapText(true);
        resultLabel.getStyleClass().add("result-label");

        ProgressBar progressBar = new ProgressBar(0); // barre de progression
        progressBar.setMaxWidth(Double.MAX_VALUE);     // prend toute la largeur
        progressBar.setPrefHeight(20);

        Button btnComparer = new Button("Comparer les textes");
        btnComparer.getStyleClass().add("btn-primary");

        // ── LAMBDA + INNER CLASS + CLONEABLE ─────────────────────────
        btnComparer.setOnAction(e -> {
            // LAMBDA : e -> { ... }

            String t1 = area1.getText();
            String t2 = area2.getText();

            if (t1.trim().isEmpty() || t2.trim().isEmpty()) {
                resultLabel.setText("⚠ Entrez les deux textes.");
                return;
            }

            // Appelle ton SimilarityAnalyzer.compare() via Analyzer (TON CODE)
            // → affiche dans la console (System.out.println de ton code)
            analyzer.compareTexts(t1, t2);

            // SimilarityResult.compute() reprend ta logique mais retourne un objet
            SimilarityResult result = SimilarityResult.compute(t1, t2);

            // Met à jour la barre de progression (0.0 à 1.0)
            progressBar.setProgress(result.getSimilarityPercent() / 100.0);

            // ── INNER CLASS : PlagiarismDetail ───────────────────────
            // NOTION : Inner class non-statique
            //   → PlagiarismDetail est définie DANS SimilarityResult
            //   → Pour l'instancier, il faut une instance de SimilarityResult
            //   → Syntaxe : result.new PlagiarismDetail()
            //   → Elle accède directement aux champs de "result" (similarityPercent, plagiarism)
            SimilarityResult.PlagiarismDetail detail = result.new PlagiarismDetail();
            // ↑ result.new → instancie l'inner class liée à "result"

            // buildReport() utilise les champs de "result" directement
            resultLabel.setText(detail.buildReport());

            // ── CLONEABLE ──────────────────────────────────────────
            // Démontre le clone : copie du résultat
            SimilarityResult copie = result.clone();
            // copie est indépendante → si result changeait, copie resterait identique
            System.out.println("Clone similarité : " + copie.getSimilarityPercent() + "%");
        });

        root.getChildren().addAll(titre, textBoxes, btnComparer, progressBar, resultLabel);
        tab.setContent(new ScrollPane(root));
        return tab;
    }

    // ══════════════════════════════════════════════════════════════
    // ONGLET 4 : LISIBILITÉ  (ReadabilityAnalyzer.java)
    // Notions : Lambda, Enum, Stream API
    // ══════════════════════════════════════════════════════════════
    private Tab buildReadabilityTab() {

        Tab tab = new Tab(AnalysisType.READABILITY.getLabel()); // ENUM

        VBox root = new VBox(12);
        root.setPadding(new Insets(16));

        Label titre = new Label("Analyse de Lisibilité");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titre.setTextFill(Color.web("#2c3e50"));

        TextArea textArea = new TextArea();
        textArea.setPromptText("Entrez le texte à évaluer...");
        textArea.setPrefRowCount(8);
        textArea.setWrapText(true);
        textArea.getStyleClass().add("text-area-style");

        Label resultLabel = new Label("Résultat ici.");
        resultLabel.setWrapText(true);
        resultLabel.getStyleClass().add("result-label");

        Button btnEvaluer = new Button("Évaluer la lisibilité");
        btnEvaluer.getStyleClass().add("btn-primary");

        // ── LAMBDA + STREAM API ───────────────────────────────────────
        btnEvaluer.setOnAction(e -> {
            // LAMBDA : e -> { ... }

            String text = textArea.getText();
            if (text.trim().isEmpty()) return;

            // Appelle ton ReadabilityAnalyzer.analyze() (TON CODE)
            analyzer.analyzeText(text); // appelle readabilityAnalyzer.analyze() à l'intérieur

            // Reproduit le calcul pour l'affichage UI
            String cleaned   = text.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", " ");
            String[] words   = cleaned.split("\\s+");
            String[] phrases = text.split("[.!?]");

            double avgWords  = (double) words.length / phrases.length;

            // ── STREAM API ─────────────────────────────────────────
            // Compte les mots de plus de 6 lettres avec Stream
            // → long count = stream de mots → filtre > 6 → compte
            long motsLongs = java.util.Arrays.stream(words)
                    // LAMBDA : w -> w.length() > 6
                    .filter(w -> w.length() > 6)
                    .count(); // compte les éléments restants

            // Détermine le niveau (même logique que ton ReadabilityAnalyzer)
            String niveau;
            if (avgWords < 15)       niveau = "✓ Facile";
            else if (avgWords < 20)  niveau = "~ Moyen";
            else                     niveau = "✗ Difficile";

            // ── VARARGS : buildMessage() ────────────────────────────
            resultLabel.setText(UIHelper.buildMessage(
                    "Niveau de lisibilité : " + niveau,
                    "Mots par phrase (moy): " + String.format("%.1f", avgWords),
                    "Mots longs (>6 car.) : " + motsLongs,
                    "Total mots           : " + words.length,
                    "Total phrases        : " + phrases.length
            ));
        });

        root.getChildren().addAll(titre, new Label("Texte :"), textArea, btnEvaluer, resultLabel);
        tab.setContent(new ScrollPane(root));
        return tab;
    }

    // ══════════════════════════════════════════════════════════════
    // ONGLET 5 : DÉTECTEUR  (Detector.java)
    // Notions : Lambda, Method reference, Varargs
    // ══════════════════════════════════════════════════════════════
    private Tab buildDetectorTab() {

        Tab tab = new Tab(AnalysisType.DETECTOR.getLabel()); // ENUM

        VBox root = new VBox(12);
        root.setPadding(new Insets(16));

        Label titre = new Label("Détecteur d'Entités");
        titre.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titre.setTextFill(Color.web("#2c3e50"));

        TextArea textArea = new TextArea();
        textArea.setPromptText("Entrez un texte contenant des URLs, emails, téléphones...");
        textArea.setPrefRowCount(7);
        textArea.setWrapText(true);
        textArea.getStyleClass().add("text-area-style");

        // Zone pour afficher ce qui est détecté
        TextArea outputArea = new TextArea();
        outputArea.setEditable(false); // lecture seule
        outputArea.setPrefRowCount(7);
        outputArea.setWrapText(true);
        outputArea.setPromptText("Les détections s'affichent ici...");
        outputArea.getStyleClass().add("text-area-style");

        // ── 3 BOUTONS avec LAMBDAS ────────────────────────────────────
        Button btnUrl = new Button("Détecter URLs");
        btnUrl.getStyleClass().add("btn-primary");

        // LAMBDA : e -> { appelle ton Detector.detectUrl() }
        btnUrl.setOnAction(e -> {
            String text = textArea.getText();
            if (text.trim().isEmpty()) return;

            // Appelle ton code Detector.detectUrl() (affiche dans console)
            detector.detectUrl(text);

            // ── STREAM API + LAMBDA : pour afficher dans l'UI ────────
            // Reproduit la logique pour collecter les URLs dans une String
            String[] mots = text.split("\\s+");
            String detected = java.util.Arrays.stream(mots)
                    // LAMBDA : filtre les mots qui sont des URLs
                    .filter(m -> m.startsWith("https://")
                             || m.startsWith("http://")
                             || m.startsWith("www."))
                    // METHOD REFERENCE : String::strip → nettoie chaque URL trouvée
                    .map(String::strip)
                    // joint les résultats avec saut de ligne
                    .collect(java.util.stream.Collectors.joining("\n"));

            // Affiche dans la zone de sortie
            outputArea.setText(detected.isEmpty()
                    ? "Aucune URL trouvée."
                    : "URLs détectées :\n" + detected);
        });

        Button btnEmail = new Button("Détecter Emails");
        btnEmail.getStyleClass().add("btn-secondary");

        // LAMBDA
        btnEmail.setOnAction(e -> {
            String text = textArea.getText();
            if (text.trim().isEmpty()) return;

            // Appelle ton code (TON CODE Detector.detectEmails())
            detector.detectEmails(text);

            // STREAM + LAMBDA pour l'UI
            String[] mots = text.split("\\s+");
            String detected = java.util.Arrays.stream(mots)
                    .filter(m -> m.contains("@") && m.contains(".")) // LAMBDA : même condition que ton code
                    .map(String::strip)  // METHOD REFERENCE : nettoie
                    .collect(java.util.stream.Collectors.joining("\n"));

            outputArea.setText(detected.isEmpty()
                    ? "Aucun email trouvé."
                    : "Emails détectés :\n" + detected);
        });

        Button btnPhone = new Button("Détecter Téléphones");
        btnPhone.getStyleClass().add("btn-secondary");

        // LAMBDA
        btnPhone.setOnAction(e -> {
            String text = textArea.getText();
            if (text.trim().isEmpty()) return;

            // Appelle ton code (TON CODE Detector.detectPhones())
            detector.detectPhones(text);

            // STREAM + LAMBDA pour l'UI
            String[] mots = text.split("\\s+");
            String detected = java.util.Arrays.stream(mots)
                    .filter(m -> { // LAMBDA avec bloc {} pour logique multi-lignes
                        // Même logique que ton detectPhones()
                        long digits = m.chars()                     // stream de chars
                                .filter(Character::isDigit)         // METHOD REFERENCE
                                // Character::isDigit ≡ c -> Character.isDigit(c)
                                .count();
                        return digits >= 8 && digits <= 15;         // même condition que ton code
                    })
                    .map(String::strip) // METHOD REFERENCE
                    .collect(java.util.stream.Collectors.joining("\n"));

            outputArea.setText(detected.isEmpty()
                    ? "Aucun téléphone trouvé."
                    : "Téléphones détectés :\n" + detected);
        });

        HBox btnBar = new HBox(10, btnUrl, btnEmail, btnPhone);

        // ── VARARGS : addLabels() ─────────────────────────────────────
        // addLabels() reçoit N Labels (varargs)
        VBox col = new VBox(8);
        UIHelper.addLabels(col,
                titre,
                new Label("Texte à analyser :"),
                new Label("→ Les résultats s'affichent ci-dessous (et dans la console)")
        );

        root.getChildren().addAll(col, textArea, btnBar,
                new Label("Résultats :"), outputArea);
        tab.setContent(new ScrollPane(root));
        return tab;
    }
}
